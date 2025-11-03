package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinnerResult;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class OutputView {
    private final NumberFormat numberFormat;

    public OutputView() {
        this.numberFormat = NumberFormat.getInstance(Locale.KOREA);
    }

    public void printErrorMessage(String message) {
        System.out.println(message);
    }

    public void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println("\n" + lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printWinnerResult(WinnerResult winnerResult, int purchaseAmount) {
        System.out.println("\n당첨 통계\n---");
        printRankLine(Rank.FIFTH, winnerResult.getCount(Rank.FIFTH));
        printRankLine(Rank.FOURTH, winnerResult.getCount(Rank.FOURTH));
        printRankLine(Rank.THIRD, winnerResult.getCount(Rank.THIRD));
        printRankLine(Rank.SECOND, winnerResult.getCount(Rank.SECOND));
        printRankLine(Rank.FIRST, winnerResult.getCount(Rank.FIRST));
        printProfitRate(winnerResult.calculateProfitRate(purchaseAmount));
    }

    private void printRankLine(Rank rank, int count) {
        String formattedPrize = numberFormat.format(rank.getPrizeMoney());
        int matchCount = rank.getMatchCount();
        if (rank == Rank.SECOND) {
            System.out.printf("%d개 일치, 보너스 볼 일치 (%s원) - %d개\n", matchCount, formattedPrize, count);
            return;
        }
        System.out.printf("%d개 일치 (%s원) - %d개\n",
                matchCount, formattedPrize, count);
    }

    private void printProfitRate(double profitRate) {
        System.out.printf("총 수익률은 %.1f%%입니다.\n", profitRate);
    }
}
