package lotto.view;

import java.util.List;
import lotto.Lotto;

public class ConsoleOutput {

    public void printPurchaseCount(int count) {
        System.out.println();
        System.out.println(count + "개를 구매했습니다.");
    }

    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
    }

    public void printStatisticsHeader() {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
    }

    public void printRankResult(String matchInfo, int prize, int count) {
        System.out.println(matchInfo + " (" + formatPrize(prize) + "원) - " + count + "개");
    }

    public void printProfitRate(double rate) {
        System.out.println("총 수익률은 " + String.format("%.1f", rate) + "%입니다.");
    }

    private String formatPrize(int prize) {
        return String.format("%,d", prize);
    }
}
