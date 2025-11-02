package lotto.view;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.PrizeInfo;

public class OutputView {
    public void printPurchaseCount(int ticketCount) {
        System.out.println();
        System.out.println(ticketCount + "개를 구매했습니다.");
    }

    public void printPurchasedLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printStatistics(Map<PrizeInfo, Long> results) {
        System.out.println("\n당첨 통계");
        System.out.println("---");
        printLine(PrizeInfo.FIFTH, results.get(PrizeInfo.FIFTH));
        printLine(PrizeInfo.FOURTH, results.get(PrizeInfo.FOURTH));
        printLine(PrizeInfo.THIRD, results.get(PrizeInfo.THIRD));
        printLine(PrizeInfo.SECOND, results.get(PrizeInfo.SECOND));
        printLine(PrizeInfo.FIRST, results.get(PrizeInfo.FIRST));
    }

    public void printYield(double yield) {
        System.out.printf("총 수익률은 %.1f%%입니다.\n", yield);
    }

    private void printLine(PrizeInfo prizeInfo, long count) {
        String prize = NumberFormat.getInstance(Locale.KOREA).format(prizeInfo.getPrize());
        System.out.printf("%s (%s원) - %d개\n", prizeInfo.getLabel(), prize, count);
    }

    public void printErrorMessage(String errorMessage) {
        System.out.println(errorMessage);
    }
}
