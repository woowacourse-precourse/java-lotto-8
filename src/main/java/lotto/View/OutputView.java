package lotto.View;

import java.text.DecimalFormat;
import java.util.List;
import lotto.Domain.Lotto;
import lotto.Domain.Rank;
import lotto.Service.LottoStatics;

public class OutputView {
    private static final DecimalFormat PRIZE_FORMAT = new DecimalFormat("#,###");

    public void printLottos(List<Lotto> lottos) {
        System.out.println("\n" + lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printError(String message) {
        System.out.println(message);
    }

    public void printStatistics(LottoStatics statistics) {
        System.out.println("\n당첨 통계");
        System.out.println("---");
        printRankStatistics(statistics);
        printProfitRate(statistics);
    }

    private void printRankStatistics(LottoStatics statistics) {
        printRank(Rank.FIFTH, statistics);
        printRank(Rank.FOURTH, statistics);
        printRank(Rank.THIRD, statistics);
        printRank(Rank.SECOND, statistics);
        printRank(Rank.FIRST, statistics);
    }

    private void printRank(Rank rank, LottoStatics statistics) {
        String message = createRankMessage(rank);
        int count = statistics.getCount(rank);
        System.out.println(message + " - " + count + "개");
    }

    private String createRankMessage(Rank rank) {
        String matchInfo = rank.getMatchCount() + "개 일치";
        if (rank.requiresBonus()) {
            matchInfo += ", 보너스 볼 일치";
        }
        return matchInfo + " (" + PRIZE_FORMAT.format(rank.getPrize()) + "원)";
    }

    private void printProfitRate(LottoStatics statistics) {
        double profitRate = statistics.calculateProfitRate();
        System.out.println("총 수익률은 " + profitRate + "%입니다.");
    }
}
