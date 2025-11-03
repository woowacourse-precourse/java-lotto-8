package lotto.view;

import lotto.domain.Rank;
import lotto.dto.LottoDTO;
import lotto.dto.PurchasedLottosDTO;
import lotto.dto.StatisticsDTO;

import java.util.Map;
import java.util.stream.Stream;

public class OutputView {
    private OutputView() {}

    public static void printPurchasedLottos(PurchasedLottosDTO lottosDTO) {
        System.out.printf("\n%d개를 구매했습니다.\n", lottosDTO.getAmount());
        for (LottoDTO lotto : lottosDTO.lottos()) {
            System.out.println(lotto.numbers());
        }
    }

    public static void printStatistics(StatisticsDTO statisticsDTO) {
        System.out.println("\n당첨 통계\n---");

        Map<Rank, Integer> results = statisticsDTO.results();

        Stream.of(Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST)
                .forEach(rank -> printRankResult(rank, results));

        printROI(statisticsDTO.roi());
    }

    private static void printRankResult(Rank rank, Map<Rank, Integer> results) {
        System.out.printf("%s (%,d원) - %d개\n",
                rank.getDescription(),
                rank.getPrizeMoney(),
                results.get(rank));
    }

    private static void printROI(double roi) {
        System.out.printf("총 수익률은 %.1f%%입니다.\n", roi);
    }
}
