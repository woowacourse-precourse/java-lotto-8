package lotto.view;


import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Rank;

import java.util.List;
import java.util.Map;

public class OutputView {

    public void printPurchaseLotto(int count, List<Lotto> lottos) {
        System.out.printf("%d개를 구매했습니다.%n",count);
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
    }
    public void printWinningStatistics(LottoResult result) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");

        printRankStatistics(result.getRankCounts());
        printReturnRate(result.getReturnRate());
    }

    private void printRankStatistics(Map<Rank, Integer> rankCounts) {
        printRank(Rank.FIFTH, rankCounts.get(Rank.FIFTH));
        printRank(Rank.FOURTH, rankCounts.get(Rank.FOURTH));
        printRank(Rank.THIRD, rankCounts.get(Rank.THIRD));
        printRank(Rank.SECOND, rankCounts.get(Rank.SECOND));
        printRank(Rank.FIRST, rankCounts.get(Rank.FIRST));
    }

    private void printRank(Rank rank, int count) {
        System.out.printf("%s - %d개%n", rank.getDescription(), count);
    }

    private void printReturnRate(double returnRate) {
        System.out.printf("총 수익률은 %.1f%%입니다.%n", returnRate);
    }
}