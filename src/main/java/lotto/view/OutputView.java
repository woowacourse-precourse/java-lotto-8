package lotto.view;

import lotto.Lotto;
import lotto.Rank;

import java.util.List;
import java.util.Map;

public class OutputView {

    public void printLottos(List<Lotto> lottos) {
        System.out.println();
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printStatistics(Map<Rank, Integer> statistics) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
        printRankStatistics(Rank.FIFTH, statistics);
        printRankStatistics(Rank.FOURTH, statistics);
        printRankStatistics(Rank.THIRD, statistics);
        printRankStatistics(Rank.SECOND, statistics);
        printRankStatistics(Rank.FIRST, statistics);
    }

    public void printProfitRate(double profitRate) {
        System.out.println("총 수익률은 " + profitRate + "%입니다.");
    }

    private void printRankStatistics(Rank rank, Map<Rank, Integer> statistics) {
        int count = statistics.getOrDefault(rank, 0);
        System.out.println(getRankMessage(rank) + " - " + count + "개");
    }

    private String getRankMessage(Rank rank) {
        String matchInfo = getMatchInfo(rank);
        String prizeMoney = String.format("%,d", rank.getPrizeMoney());
        return matchInfo + " (" + prizeMoney + "원)";
    }

    private String getMatchInfo(Rank rank) {
        if (rank == Rank.FIRST) {
            return "6개 일치";
        }
        if (rank == Rank.SECOND) {
            return "5개 일치, 보너스 볼 일치";
        }
        if (rank == Rank.THIRD) {
            return "5개 일치";
        }
        if (rank == Rank.FOURTH) {
            return "4개 일치";
        }
        return "3개 일치";
    }
}