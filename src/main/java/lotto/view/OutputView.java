package lotto.view;

import java.util.List;
import lotto.controller.dto.LottosDto;
import lotto.controller.dto.StatisticsDto;
import lotto.domain.Rank;

public class OutputView {

    public void printPurchasedLottos(LottosDto lottosDto) {
        System.out.printf("\n%d개를 구매했습니다.\n", lottosDto.count());

        for (List<Integer> lotto : lottosDto.lottos()) {
            System.out.println(lotto);
        }
    }

    public void printStatistics(StatisticsDto statisticsDto) {
        System.out.println("\n당첨 통계");
        System.out.println("---");

        printWinningResult(statisticsDto, Rank.FIFTH);
        printWinningResult(statisticsDto, Rank.FOURTH);
        printWinningResult(statisticsDto, Rank.THIRD);
        printWinningResult(statisticsDto, Rank.SECOND);
        printWinningResult(statisticsDto, Rank.FIRST);

        System.out.printf("총 수익률은 %s입니다.\n", statisticsDto.profitRate());
    }

    public void printErrorMessage(String errorMessage) {
        System.out.println(errorMessage);
    }

    private static void printWinningResult(StatisticsDto statisticsDto, Rank rank) {
        System.out.printf("%s (%,d원) - %d개\n",
                rank.getResultComment(),
                rank.getPrize().longValue(),
                statisticsDto.rankCounts().getOrDefault(rank, 0));
    }
}
