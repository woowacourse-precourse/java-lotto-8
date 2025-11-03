package lotto;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Map;

public final class OutputView {
    private OutputView() {}

    public static void printError(String msg) {
        System.out.println(msg.startsWith("[ERROR]") ? msg : "[ERROR] " + msg);
    }

    public static void printCount(int count) {
        System.out.println();
        System.out.println(NumberFormat.getNumberInstance(Locale.KOREA).format(count) + "개를 구매했습니다.");
    }

    public static void printTickets(LottoBundle bundle) {
        for (Lotto t : bundle.tickets()) {
            System.out.println(t); // [1, 3, 5, 14, 22, 45]
        }
    }

    public static void printStatistics(Result result) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
        Map<Rank, Integer> m = result.snapshot();
        System.out.println("3개 일치 (5,000원) - " + m.get(Rank.FIFTH) + "개");
        System.out.println("4개 일치 (50,000원) - " + m.get(Rank.FOURTH) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + m.get(Rank.THIRD) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + m.get(Rank.SECOND) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + m.get(Rank.FIRST) + "개");
    }

    public static void printYield(String rate) {
        System.out.println("총 수익률은 " + rate + "입니다.");
    }
}
