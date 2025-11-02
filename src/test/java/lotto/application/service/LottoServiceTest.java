package lotto.application.service;

import lotto.application.port.inbound.LottoUseCase;
import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.inbound.model.Result;
import lotto.application.port.inbound.model.WinningLottoRow;
import lotto.application.port.inbound.model.WinningStatistic;
import lotto.application.port.outbound.LottoNumberGenerator;
import lotto.interfaces.adapter.inbound.input.LottoInput;
import lotto.interfaces.adapter.inbound.parse.LottoNumberParser;
import lotto.interfaces.adapter.inbound.parse.Parser;
import lotto.interfaces.adapter.outbound.OutputMessages;
import lotto.interfaces.adapter.outbound.WinningPlaceMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;


class LottoServiceTest {
    private static final DecimalFormat decimalFormat = new DecimalFormat("#,##0.0");
    private static final List<Integer> WINNING_NUMBERS = List.of(1, 2, 3, 4, 5, 6);
    private static final int BONUS_NUMBER = 7;
    private static final List<List<Integer>> FIXED_LOTTO_NUMBERS = List.of(
            List.of(8, 21, 23, 41, 42, 43), List.of(3, 5, 11, 16, 32, 38),
            List.of(7, 11, 16, 35, 36, 44), List.of(1, 8, 11, 31, 41, 42),
            List.of(13, 14, 16, 38, 42, 45), List.of(7, 11, 30, 40, 42, 43),
            List.of(2, 13, 22, 32, 38, 45), List.of(1, 3, 5, 14, 22, 45)
    );

    private final FixedLottoGenerator fixedLottoGenerator = new FixedLottoGenerator(FIXED_LOTTO_NUMBERS);
    private final LottoTicketsFactory lottoTicketsFactory = new LottoTicketsFactory(fixedLottoGenerator);
    private final LottoUseCase lottoUseCase = new LottoService(
            new RandomGenerateTicketService(lottoTicketsFactory),
            new WinningLottoService(),
            new CalculateProfitService()
    );

    @Test
    @DisplayName("통합 테스트")
    void 통합_테스트() {
        // give
        LottoInput mockLottoInput = new MockLottoInput("8000", "1,2,3,4,5,6", "7");

        // when
        long money = lottoUseCase.validatePurchaseMoney(mockLottoInput.askPurchaseMoney());
        long purchaseAbleLottoCount = lottoUseCase.calculatePurchaseAbleLottoCount(money);

        List<LottoRow> lottoRows = lottoUseCase.createLottoTickets(purchaseAbleLottoCount);
        List<List<Integer>> lottoTickets = lottoRows.stream()
                .map(LottoRow::numbers)
                .toList();

        LottoRow lottoRow = lottoUseCase.validateWinningNumbers(mockLottoInput.askNumbers());
        WinningLottoRow winningLottoRow = lottoUseCase.validateBonusAndCompose(lottoRow, mockLottoInput.askBonusNumber());

        Result result = lottoUseCase.compute(money, lottoRows, winningLottoRow);

        // then
        assertThat(money).isEqualTo(8000);
        assertThat(purchaseAbleLottoCount).isEqualTo(8);
        assertThat(lottoTickets).isEqualTo(FIXED_LOTTO_NUMBERS);

        assertThat(winningLottoRow.numbers()).isEqualTo(WINNING_NUMBERS);
        assertThat(winningLottoRow.bonusNumber()).isEqualTo(BONUS_NUMBER);
        assertThat(result.totalAmountPercentage().compareTo(BigDecimal.valueOf(62.5)) == 0).isTrue();

        assertThat(output(purchaseAbleLottoCount, lottoRows, result.winningStatistics(), result.totalAmountPercentage()))
                .isEqualTo("""
                        구입금액을 입력해 주세요.
                        
                        8개를 구매했습니다.
                        [8, 21, 23, 41, 42, 43]
                        [3, 5, 11, 16, 32, 38]
                        [7, 11, 16, 35, 36, 44]
                        [1, 8, 11, 31, 41, 42]
                        [13, 14, 16, 38, 42, 45]
                        [7, 11, 30, 40, 42, 43]
                        [2, 13, 22, 32, 38, 45]
                        [1, 3, 5, 14, 22, 45]
                        
                        당첨 번호를 입력해 주세요.
                        
                        보너스 번호를 입력해 주세요.
                        
                        당첨 통계
                        ---
                        3개 일치 (5,000원) - 1개
                        4개 일치 (50,000원) - 0개
                        5개 일치 (1,500,000원) - 0개
                        5개 일치, 보너스 볼 일치 (30,000,000원) - 0개
                        6개 일치 (2,000,000,000원) - 0개
                        총 수익률은 62.5%입니다."""
                );
    }
    @Test
    @DisplayName("통합 테스트 2등")
    void 통합_테스트_2등() {
        // give
        LottoInput mockLottoInput = new MockLottoInput("8000", "1,3,5,14,22,43", "45");

        // when
        long money = lottoUseCase.validatePurchaseMoney(mockLottoInput.askPurchaseMoney());
        long purchaseAbleLottoCount = lottoUseCase.calculatePurchaseAbleLottoCount(money);
        List<LottoRow> lottoRows = lottoUseCase.createLottoTickets(purchaseAbleLottoCount);
        LottoRow lottoRow = lottoUseCase.validateWinningNumbers(mockLottoInput.askNumbers());
        WinningLottoRow winningLottoRow = lottoUseCase.validateBonusAndCompose(lottoRow, mockLottoInput.askBonusNumber());
        Result result = lottoUseCase.compute(money, lottoRows, winningLottoRow);

        // then
        assertThat(result.totalAmountPercentage().compareTo(BigDecimal.valueOf(375_000)) == 0).isTrue();
        assertThat(output(purchaseAbleLottoCount, lottoRows, result.winningStatistics(), result.totalAmountPercentage()))
                .isEqualTo("""
                        구입금액을 입력해 주세요.
                        
                        8개를 구매했습니다.
                        [8, 21, 23, 41, 42, 43]
                        [3, 5, 11, 16, 32, 38]
                        [7, 11, 16, 35, 36, 44]
                        [1, 8, 11, 31, 41, 42]
                        [13, 14, 16, 38, 42, 45]
                        [7, 11, 30, 40, 42, 43]
                        [2, 13, 22, 32, 38, 45]
                        [1, 3, 5, 14, 22, 45]
                        
                        당첨 번호를 입력해 주세요.
                        
                        보너스 번호를 입력해 주세요.
                        
                        당첨 통계
                        ---
                        3개 일치 (5,000원) - 0개
                        4개 일치 (50,000원) - 0개
                        5개 일치 (1,500,000원) - 0개
                        5개 일치, 보너스 볼 일치 (30,000,000원) - 1개
                        6개 일치 (2,000,000,000원) - 0개
                        총 수익률은 375,000.0%입니다."""
                );
    }
    @Test
    @DisplayName("통합 테스트 3등")
    void 통합_테스트_3등() {
        // give
        LottoInput mockLottoInput = new MockLottoInput("8000", "1,3,5,14,22,43", "42");

        // when
        long money = lottoUseCase.validatePurchaseMoney(mockLottoInput.askPurchaseMoney());
        long purchaseAbleLottoCount = lottoUseCase.calculatePurchaseAbleLottoCount(money);
        List<LottoRow> lottoRows = lottoUseCase.createLottoTickets(purchaseAbleLottoCount);
        LottoRow lottoRow = lottoUseCase.validateWinningNumbers(mockLottoInput.askNumbers());
        WinningLottoRow winningLottoRow = lottoUseCase.validateBonusAndCompose(lottoRow, mockLottoInput.askBonusNumber());
        Result result = lottoUseCase.compute(money, lottoRows, winningLottoRow);

        // then
        assertThat(result.totalAmountPercentage().compareTo(BigDecimal.valueOf(18_750)) == 0).isTrue();
        assertThat(output(purchaseAbleLottoCount, lottoRows, result.winningStatistics(), result.totalAmountPercentage()))
                .isEqualTo("""
                        구입금액을 입력해 주세요.
                        
                        8개를 구매했습니다.
                        [8, 21, 23, 41, 42, 43]
                        [3, 5, 11, 16, 32, 38]
                        [7, 11, 16, 35, 36, 44]
                        [1, 8, 11, 31, 41, 42]
                        [13, 14, 16, 38, 42, 45]
                        [7, 11, 30, 40, 42, 43]
                        [2, 13, 22, 32, 38, 45]
                        [1, 3, 5, 14, 22, 45]
                        
                        당첨 번호를 입력해 주세요.
                        
                        보너스 번호를 입력해 주세요.
                        
                        당첨 통계
                        ---
                        3개 일치 (5,000원) - 0개
                        4개 일치 (50,000원) - 0개
                        5개 일치 (1,500,000원) - 1개
                        5개 일치, 보너스 볼 일치 (30,000,000원) - 0개
                        6개 일치 (2,000,000,000원) - 0개
                        총 수익률은 18,750.0%입니다."""
                );
    }


    private String output(long purchaseAbleLottCount, List<LottoRow> lottoRows, List<WinningStatistic> winningStatistics, BigDecimal totalAmountPercentage) {
        String ticketsBlock = lottoRows.stream()
                .map(LottoRow::numbers)
                .map(OutputMessages.PURCHASE_LOTTO_TICKETS_BODY::formatObject)
                .collect(Collectors.joining(""));

        String winningStatisticsBody = winningStatistics.stream()
                .sorted(Comparator.comparingInt(WinningStatistic::ordinal).reversed())
                .map(this::formatStatLine)
                .collect(Collectors.joining(""));
        return StringJoiner(purchaseAbleLottCount, totalAmountPercentage, ticketsBlock, winningStatisticsBody);
    }

    private String StringJoiner(long purchaseAbleLottCount, BigDecimal totalAmountPercentage, String ticketsBlock, String winningStatisticsBody) {
        return String.join("",
                OutputMessages.PURCHASE_MONEY_PROMPT.formatObject(),
                OutputMessages.PURCHASE_LOTTO_TICKETS_HEADER.formatObject(purchaseAbleLottCount),
                ticketsBlock,
                OutputMessages.WINNING_NUMBER_PROMPT.formatObject(),
                OutputMessages.BONUS_NUMBER_PROMPT.formatObject(),
                OutputMessages.WINNING_RESULT_HEADER.formatObject(),
                winningStatisticsBody,
                OutputMessages.WINNING_RESULT_PROFIT_BODY.formatObject(decimalFormat.format(totalAmountPercentage)));
    }

    private String formatStatLine(WinningStatistic winningStatistics) {
        String message = WinningPlaceMessage.findByCode(winningStatistics.code());
        return OutputMessages.WINNING_RESULT_STATISTICS_BODY.formatObject(message, winningStatistics.quantity());
    }

    private static final class FixedLottoGenerator implements LottoNumberGenerator {
        private final List<List<Integer>> fixedNumbers;
        private final int size;
        private int index = 0;


        private FixedLottoGenerator(List<List<Integer>> fixedNumbers) {
            this.fixedNumbers = fixedNumbers;
            this.size = fixedNumbers.size();
        }

        @Override
        public List<Integer> generate() {
            return fixedNumbers.get((index++) % size);
        }
    }

    private static final class MockLottoInput implements LottoInput {
        private final Parser<List<String>> parser = new LottoNumberParser();
        private final String money;
        private final String winningNumbers;
        private final String bonusNumber;

        public MockLottoInput(String money, String winningNumbers, String bonusNumber) {
            this.money = money;
            this.winningNumbers = winningNumbers;
            this.bonusNumber = bonusNumber;
        }

        @Override
        public List<Integer> askNumbers() {
            return parser.parse(winningNumbers).stream()
                    .map(Integer::parseInt)
                    .toList();
        }

        @Override
        public long askPurchaseMoney() {
            return Long.parseLong(money);
        }

        @Override
        public int askBonusNumber() {
            return Integer.parseInt(bonusNumber);
        }
    }
}
