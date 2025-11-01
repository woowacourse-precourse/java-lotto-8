package lotto.application.service;

import lotto.application.port.inbound.CalculateProfitUseCase;
import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.inbound.model.Result;
import lotto.application.port.inbound.model.WinningLottoRow;
import lotto.application.port.inbound.model.WinningStatistic;
import lotto.interfaces.adapter.outbound.OutputMessages;
import lotto.interfaces.adapter.outbound.WinningPlaceMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

class CalculateProfitServiceTest {
    private static final List<List<Integer>> FIXED_LOTTO_NUMBERS = List.of(
            List.of(8, 12, 23, 41, 42, 43), List.of(3, 5, 11, 16, 32, 38),
            List.of(7, 11, 16, 35, 36, 44), List.of(1, 8, 11, 31, 41, 42),
            List.of(13, 14, 16, 38, 42, 45), List.of(7, 11, 30, 40, 42, 43),
            List.of(2, 13, 22, 32, 38, 45), List.of(1, 3, 5, 14, 22, 45));
    private final CalculateProfitUseCase calculateProfitUseCase = new CalculateProfitService();

    @Test
    @DisplayName("당첨 통계 및 수익률 테스트")
    void 당첨_통계_및_수익률_테스트() {
        // give
        long money = 8000;
        List<LottoRow> lottoRows = createLottoRows();
        WinningLottoRow winningLottoRow = new WinningLottoRow(List.of(1, 2, 3, 4, 5, 6), 7);

        // when
        Result result = calculateProfitUseCase.calculateProfitResult(money, lottoRows, winningLottoRow);
        List<WinningStatistic> winningStatistics = result.winningStatistics();

        // then
        String winningStatisticsBody = winningStatistics.stream()
                .sorted(Comparator.comparingInt(WinningStatistic::ordinal).reversed())
                .map(this::formatStatLine)
                .collect(Collectors.joining(""));

        assertThat(winningStatisticsBody)
                .contains("3개 일치 (5,000원) - 1개", "4개 일치 (50,000원) - 0개",
                        "5개 일치 (1,500,000원) - 0개", "5개 일치, 보너스 볼 일치 (30,000,000원) - 0개",
                        "6개 일치 (2,000,000,000원) - 0개");
        assertThat(result.totalAmountPercentage().compareTo(new BigDecimal("62.5")) == 0).isTrue();
    }

    private List<LottoRow> createLottoRows() {
        return FIXED_LOTTO_NUMBERS.stream()
                .map(LottoRow::new)
                .toList();
    }

    private String formatStatLine(WinningStatistic winningStatistics) {
        String message = WinningPlaceMessage.findByCode(winningStatistics.code());
        return OutputMessages.WINNING_RESULT_STATISTICS_BODY.formatObject(message, winningStatistics.quantity());
    }

}
