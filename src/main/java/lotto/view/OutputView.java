package lotto.view;

import lotto.model.Lotto;
import lotto.model.LottoResult;
import lotto.model.WinningRank;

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
        
        // 5등부터 1등까지 순서대로 출력
        printRankStatistics(WinningRank.FIFTH, statistics.get(WinningRank.FIFTH));
        printRankStatistics(WinningRank.FOURTH, statistics.get(WinningRank.FOURTH));
        printRankStatistics(WinningRank.THIRD, statistics.get(WinningRank.THIRD));
        printRankStatistics(WinningRank.SECOND, statistics.get(WinningRank.SECOND));
        printRankStatistics(WinningRank.FIRST, statistics.get(WinningRank.FIRST));
    }

    private void printRankStatistics(WinningRank rank, int lottoCount) {
        String message = getRankMessage(rank);
        System.out.println(message + " - " + lottoCount + "개");
    }

    // 당첨 등수에 따른 출력 메시지 반환
    private String getRankMessage(WinningRank rank) {
        return rank.getStatisticsMessage();
    }

    public void printProfitRate(double profitRate) {
        System.out.println("총 수익률은 " + profitRate + "%입니다.");
    }
}