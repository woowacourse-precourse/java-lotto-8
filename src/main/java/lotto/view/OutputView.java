package lotto.view;

import java.util.List;
import java.util.Map;
import lotto.domain.Rank;
import lotto.dto.LottoDTO;
import lotto.dto.StatisticsDTO;

public class OutputView {

    public void printPurchaseAmount(int count) {
        System.out.println(
                OutputMessages.PURCHASE_AMOUNT.getFormattedOutputMessage(count)
        );
    }

    public void printLottos(List<LottoDTO> lottos) {
        lottos.forEach(lotto -> {
            System.out.println(lotto.numbers());
        });
        printNewLine();
    }

    public void printStatistics(StatisticsDTO statisticsDTO) {
        printStatisticsHeader();
        printRankStatistics(statisticsDTO.statistics());
        printProfitRate(statisticsDTO.profitRate());
    }

    public void printError(String message) {
        System.out.println(message);
    }

    public void printNewLine() {
        System.out.println();
    }

    private void printStatisticsHeader() {
        System.out.println(
                OutputMessages.STATISTICS_HEADER.getOutputMessage()
        );
    }

    private void printRankStatistics(Map<Rank, Integer> statistics) {
        for (Rank rank : Rank.getDisplayRanks()) {
            int count = statistics.getOrDefault(rank, 0);

            if (rank == Rank.SECOND) {
                printSecondStatistic(rank, count);
                continue;
            }

            printStatisticsWithoutSecond(rank, count);
        }
    }

    private void printProfitRate(double profitRate) {
        System.out.println(
                OutputMessages.PROFIT_RATE.getFormattedOutputMessage(profitRate)
        );
    }

    private void printStatisticsWithoutSecond(Rank rank, int count) {
        System.out.println(
                OutputMessages.RANK_RESULT.getFormattedOutputMessage(
                        rank.getMatchCount(),
                        rank.getPrizeMoney(),
                        count
                )
        );
    }

    private void printSecondStatistic(Rank rank, int count) {
        System.out.println(
                OutputMessages.SECOND_RESULT.getFormattedOutputMessage(
                        rank.getMatchCount(),
                        rank.getPrizeMoney(),
                        count
                )
        );
    }
}
