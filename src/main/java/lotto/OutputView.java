package lotto;

import java.text.DecimalFormat;
import java.util.List;

public class OutputView {
    
    public void printLottos(List<Lotto> lottos) {
        System.out.println("\n" + lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }
    
    public void printWinningStatistics(WinningStatistics statistics) {
        System.out.println("\n당첨 통계");
        System.out.println("---");
        printRankStatistics(Rank.FIFTH, statistics);
        printRankStatistics(Rank.FOURTH, statistics);
        printRankStatistics(Rank.THIRD, statistics);
        printRankStatistics(Rank.SECOND, statistics);
        printRankStatistics(Rank.FIRST, statistics);
        printProfitRate(statistics);
    }
    
    private void printRankStatistics(Rank rank, WinningStatistics statistics) {
        String message = createRankMessage(rank);
        int count = statistics.getWinningCount(rank);
        System.out.println(message + " - " + count + "개");
    }
    
    private String createRankMessage(Rank rank) {
        DecimalFormat formatter = new DecimalFormat("#,###");
        if (rank == Rank.SECOND) {
            return rank.getMatchCount() + "개 일치, 보너스 볼 일치 (" + formatter.format(rank.getPrize()) + "원)";
        }
        return rank.getMatchCount() + "개 일치 (" + formatter.format(rank.getPrize()) + "원)";
    }
    
    private void printProfitRate(WinningStatistics statistics) {
        double profitRate = statistics.calculateProfitRate();
        DecimalFormat formatter = new DecimalFormat("#,##0.0");
        System.out.println("총 수익률은 " + formatter.format(profitRate) + "%입니다.");
    }
}