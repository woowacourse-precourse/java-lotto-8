package lotto;

import java.util.List;

public class OutputView {

    public void printPurchaseResult(List<Lotto> lottos) {
        System.out.println();
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            printLotto(lotto);
        }
    }

    private void printLotto(Lotto lotto) {
        System.out.println(lotto.getNumbers());
    }

    public void printStatistics(LottoResult result, int purchaseAmount) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");

        for (Rank rank : result.getWinningRanks()) {
            printRankStatistics(rank, result.getCount(rank));
        }

        printProfitRate(result.calculateProfitRate(purchaseAmount));
    }

    private void printRankStatistics(Rank rank, int count) {
        System.out.println(rank.getDescription() + " - " + count + "개");
    }

    private void printProfitRate(double profitRate) {
        System.out.println("총 수익률은 " + profitRate + "%입니다.");
    }
}