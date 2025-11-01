package lotto;

import java.util.List;
import java.util.Map;

public class OutputView {

    public void printLottoCount(int count) {
        System.out.println();
        System.out.println(count + "개를 구매했습니다.");
    }

    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            printSingleLotto(lotto);
        }
    }

    private void printSingleLotto(Lotto lotto) {
        List<Integer> sortedNumbers = lotto.getSortedNumbers();
        System.out.println(sortedNumbers);
    }

    public void printStatistics(LottoResult result) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
        
        Map<WinningRank, Integer> statistics = result.getStatistics();
        
        printRankStatistics(WinningRank.FIFTH, statistics.get(WinningRank.FIFTH));
        printRankStatistics(WinningRank.FOURTH, statistics.get(WinningRank.FOURTH));
        printRankStatistics(WinningRank.THIRD, statistics.get(WinningRank.THIRD));
        printRankStatistics(WinningRank.SECOND, statistics.get(WinningRank.SECOND));
        printRankStatistics(WinningRank.FIRST, statistics.get(WinningRank.FIRST));
    }

    private void printRankStatistics(WinningRank rank, int count) {
        String message = getRankMessage(rank);
        System.out.println(message + " - " + count + "개");
    }

    private String getRankMessage(WinningRank rank) {
        if (rank == WinningRank.FIRST) {
            return "6개 일치 (2,000,000,000원)";
        }
        if (rank == WinningRank.SECOND) {
            return "5개 일치, 보너스 볼 일치 (30,000,000원)";
        }
        if (rank == WinningRank.THIRD) {
            return "5개 일치 (1,500,000원)";
        }
        if (rank == WinningRank.FOURTH) {
            return "4개 일치 (50,000원)";
        }
        if (rank == WinningRank.FIFTH) {
            return "3개 일치 (5,000원)";
        }
        return "";
    }

    public void printProfitRate(double profitRate) {
        System.out.println("총 수익률은 " + profitRate + "%입니다.");
    }
}