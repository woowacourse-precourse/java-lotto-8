package lotto.service;

import lotto.model.*;
import lotto.model.generator.LottoNumberGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class LottoServiceImplTest {

    static class FakeGenerator implements LottoNumberGenerator {
        private final List<List<Integer>> sequences;
        private int idx = 0;

        FakeGenerator(List<List<Integer>> sequences) {
            this.sequences = sequences;
        }

        @Override
        public List<Integer> generate() {
            List<Integer> out = sequences.get(idx);
            idx = (idx + 1) % sequences.size();
            return out;
        }
    }

    @Test
    @DisplayName("purchaseTickets: Money의 ticketCount만큼 티켓을 생성하고 번호는 정렬되어야 한다")
    void purchaseTickets_createsTicketsAndSorted() {
        // given: 정렬되지 않은 번호 시퀀스 3개 (Money=3000 → 3장)
        List<List<Integer>> seq = List.of(
                Arrays.asList(6, 1, 3, 2, 5, 4),
                Arrays.asList(45, 1, 44, 2, 43, 3),
                Arrays.asList(10, 9, 8, 7, 6, 5)
        );
        LottoNumberGenerator gen = new FakeGenerator(seq);
        LottoService service = new LottoServiceImpl(gen);

        // when
        Money money = Money.of(3000);
        LottoTickets tickets = service.purchaseTickets(money);

        // then
        assertEquals(3, tickets.size(), "티켓 수량이 일치해야 한다.");
        assertEquals(List.of(1,2,3,4,5,6), tickets.asList().get(0).getNumbers());
        assertEquals(List.of(1,2,3,43,44,45), tickets.asList().get(1).getNumbers());
        assertEquals(List.of(5,6,7,8,9,10), tickets.asList().get(2).getNumbers());
    }

    @Test
    @DisplayName("evaluate: 당첨 결과 집계가 정확해야 한다(1등/2등/5등 포함 예시)")
    void evaluate_countsRanksCorrectly() {
        // given: 서비스는 사용하지만 생성은 직접 구성(평가 로직만 검증)
        LottoService service = new LottoServiceImpl(() -> {
            throw new UnsupportedOperationException("not used in this test");
        });

        // 당첨: 1,2,3,4,5,6 / 보너스: 7
        WinningLotto winning = new WinningLotto(List.of(1,2,3,4,5,6), 7);

        // 티켓 3장: 1등, 2등, 5등 각 1장
        Lotto t1 = new Lotto(List.of(1,2,3,4,5,6));       // 6개 일치 → FIRST
        Lotto t2 = new Lotto(List.of(1,2,3,4,5,7));       // 5개 + 보너스 → SECOND
        Lotto t3 = new Lotto(List.of(1,2,3,10,11,12));    // 3개 → FIFTH
        LottoTickets tickets = new LottoTickets(List.of(t1, t2, t3));

        // when
        LottoResult result = service.evaluate(tickets, winning);

        // then
        assertEquals(1, result.countOf(LottoRank.FIRST));
        assertEquals(1, result.countOf(LottoRank.SECOND));
        assertEquals(0, result.countOf(LottoRank.THIRD));
        assertEquals(0, result.countOf(LottoRank.FOURTH));
        assertEquals(1, result.countOf(LottoRank.FIFTH));
        assertEquals(0, result.countOf(LottoRank.NONE));
    }

    @Test
    @DisplayName("calculateProfitRate: 총 상금/투자금 비율을 소수점 한 자리까지 반올림한다(예: 62.5%)")
    void calculateProfitRate_returnsRoundedPercent() {
        // given
        LottoService service = new LottoServiceImpl(() -> {
            throw new UnsupportedOperationException("not used in this test");
        });

        // 당첨 통계: 5등 1개만
        Map<LottoRank, Integer> counts = new EnumMap<>(LottoRank.class);
        counts.put(LottoRank.FIFTH, 1);
        LottoResult result = new LottoResult(counts);

        // 투자금 8000원 → 예시와 동일하게 62.5%
        Money money = Money.of(8000);

        // when
        double rate = service.calculateProfitRate(result, money);

        // then
        assertEquals(62.5, rate, 0.0001);
    }
}
