package lotto.io;

import lotto.domain.LottoOrder;
import lotto.domain.WinningResult;

public class OutputView {

    private OutputView() {
    }

    public static void showPurchaseResult(LottoOrder lottoOrder) {
        System.out.println();
        System.out.println(lottoOrder);
    }

    public static void showWinningStatistics(WinningResult winningResult) {
        System.out.println("\n당첨 통계");
        System.out.println("---");
        System.out.println(winningResult);
    }
}
