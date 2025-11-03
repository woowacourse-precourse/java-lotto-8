package lotto.controller;

import lotto.model.*;
import lotto.service.LottoServiceImpl;
import lotto.validation.ValidationFacade;
import lotto.view.InputView;
import lotto.view.OutputView;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("LottoController 단위 테스트 (재입력 루프 대응)")
class LottoControllerTest {

    /** 입력을 순서대로 반환하는 InputView Stub (재입력 시나리오 지원) */
    static class SeqInputView extends InputView {
        private final Deque<String> amounts = new ArrayDeque<>();
        private final Deque<String> winnings = new ArrayDeque<>();
        private final Deque<String> bonuses = new ArrayDeque<>();

        SeqInputView(List<String> amountSeq, List<String> winningSeq, List<String> bonusSeq) {
            amounts.addAll(amountSeq);
            winnings.addAll(winningSeq);
            bonuses.addAll(bonusSeq);
        }

        @Override
        public String inputPurchaseAmount() {
            return amounts.isEmpty() ? "" : amounts.removeFirst();
        }

        @Override
        public String inputWinningNumbers() {
            return winnings.isEmpty() ? "" : winnings.removeFirst();
        }

        @Override
        public String inputBonusNumber() {
            return bonuses.isEmpty() ? "" : bonuses.removeFirst();
        }
    }

    /** 출력 파라미터를 캡처하는 OutputView Spy */
    static class SpyOutputView extends OutputView {
        int printedTicketsCount = -1;
        final List<List<Integer>> printedTicketsNumbers = new ArrayList<>();
        boolean printedStatisticsCalled = false;
        LottoResult printedResult;
        Double printedProfitRate;
        final List<String> errors = new ArrayList<>();

        @Override
        public void printLottoTickets(LottoTickets lottoTickets) {
            printedTicketsCount = lottoTickets.size();
            for (Lotto t : lottoTickets.asList()) {
                printedTicketsNumbers.add(t.getNumbers());
            }
        }

        @Override
        public void printStatistics(LottoResult result, double profitRate) {
            printedStatisticsCalled = true;
            printedResult = result;
            printedProfitRate = profitRate;
        }

        @Override
        public void printError(String message) {
            errors.add(message);
        }
    }

    /** ValidationFacade Stub: 금액 입력이 "1000j"면 예외, 그 외는 정상 처리 */
    static class ScriptValidationFacade extends ValidationFacade {
        private final List<Integer> fixedWinning;
        private final int fixedBonus;

        ScriptValidationFacade(List<Integer> fixedWinning, int fixedBonus) {
            this.fixedWinning = fixedWinning;
            this.fixedBonus = fixedBonus;
        }

        @Override
        public Money parseAndValidatePurchaseAmount(String input) {
            if ("1000j".equals(input)) {
                throw new IllegalArgumentException("[ERROR] 금액 형식이 올바르지 않습니다.");
            }
            return Money.of(Integer.parseInt(input));
        }

        @Override
        public List<Integer> parseAndValidateLottoNumbers(String input) {
            // 테스트 단순화를 위해 바로 고정값 사용
            return fixedWinning;
        }

        @Override
        public int parseAndValidateBonusNumber(String input) {
            return fixedBonus;
        }
    }

    /** 서비스 더블: 고정 결과 반환 */
    static class FakeService extends LottoServiceImpl {
        private final LottoTickets tickets;
        private final LottoResult result;
        private final double rate;

        FakeService(LottoTickets tickets, LottoResult result, double rate) {
            super(() -> List.of(1,2,3,4,5,6));
            this.tickets = tickets;
            this.result = result;
            this.rate = rate;
        }
        @Override public LottoTickets purchaseTickets(Money money) { return tickets; }
        @Override public LottoResult evaluate(LottoTickets tickets, WinningLotto winning) { return result; }
        @Override public double calculateProfitRate(LottoResult result, Money money) { return rate; }
    }

    @Test
    @DisplayName("정상 플로우: 금액→티켓 출력→당첨/보너스→통계/수익률 출력")
    void run_success_flow() {
        // given
        SeqInputView in = new SeqInputView(
                List.of("8000"),              // 금액
                List.of("1,2,3,4,5,6"),       // 당첨
                List.of("7")                  // 보너스
        );
        SpyOutputView out = new SpyOutputView();
        ScriptValidationFacade validator = new ScriptValidationFacade(List.of(1,2,3,4,5,6), 7);

        LottoTickets tickets = new LottoTickets(List.of(
                new Lotto(List.of(8, 21, 23, 41, 42, 43)),
                new Lotto(List.of(3, 5, 11, 16, 32, 38))
        ));
        Map<LottoRank, Integer> counts = new EnumMap<>(LottoRank.class);
        counts.put(LottoRank.FIFTH, 1);
        LottoResult result = new LottoResult(counts);
        FakeService service = new FakeService(tickets, result, 62.5);

        LottoController controller = new LottoController(in, out, service, validator);

        // when
        controller.run();

        // then
        assertEquals(2, out.printedTicketsCount);
        assertEquals(List.of(8,21,23,41,42,43), out.printedTicketsNumbers.getFirst());
        assertTrue(out.printedStatisticsCalled);
        assertEquals(1, out.printedResult.countOf(LottoRank.FIFTH));
        assertEquals(62.5, out.printedProfitRate, 0.0001);
        assertTrue(out.errors.isEmpty());
    }

    @Test
    @DisplayName("재입력 플로우: 금액 1차 실패([ERROR] 출력) → 2차 정상 입력으로 진행")
    void run_retry_on_invalid_amount_then_success() {
        // given: 금액은 "1000j" → "8000" 순으로 입력됨
        SeqInputView in = new SeqInputView(
                List.of("1000j", "8000"),
                List.of("1,2,3,4,5,6"),
                List.of("7")
        );
        SpyOutputView out = new SpyOutputView();
        ScriptValidationFacade validator = new ScriptValidationFacade(List.of(1,2,3,4,5,6), 7);

        LottoTickets tickets = new LottoTickets(List.of(
                new Lotto(List.of(8, 21, 23, 41, 42, 43))
        ));
        LottoResult result = new LottoResult(Map.of(LottoRank.NONE, 1));
        FakeService service = new FakeService(tickets, result, 0.0);

        LottoController controller = new LottoController(in, out, service, validator);

        // when
        controller.run();

        // then: 첫 입력에서 에러 한 번 찍혔는지
        assertFalse(out.errors.isEmpty());
        assertEquals("[ERROR] 금액 형식이 올바르지 않습니다.", out.errors.getFirst());

        // 이후 정상 진행되었는지
        assertEquals(1, out.printedTicketsCount);
        assertTrue(out.printedStatisticsCalled);
    }
}
