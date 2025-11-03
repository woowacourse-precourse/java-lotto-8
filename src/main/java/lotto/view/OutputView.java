package lotto.view;

import lotto.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Rank;

import java.util.List;
import java.util.Map;

public class OutputView {

    private OutputView() {
    }

    public static void printPurchaseCount(int count) {
        System.out.printf("\n%d개를 구매했습니다.%n", count);
    }

    public static void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
    }

    public static void printStatistics(LottoResult lottoResult) {
        printHeader();
        printRanks(lottoResult.getResult());
    }

    private static void printHeader() {
        System.out.println("당첨 통계");
        System.out.println("---");
    }

    private static void printRanks(Map<Rank, Integer> results) {
        for (Rank rank : Rank.values()) {
            if (rank == Rank.NONE) continue;
            System.out.printf("%d개 일치%s (%s원) - %d개%n",
                    rank.getMatchCount(),
                    rank == Rank.SECOND ? ", 보너스 볼 일치" : "",
                    String.format("%,d", rank.getPrize()),
                    results.getOrDefault(rank, 0));
        }
    }

    public static void printRate(double profitRate) {
        System.out.printf("총 수익률은 %.1f%%입니다.%n", profitRate);
    }
}