package lotto.view;

import java.text.DecimalFormat;
import java.util.List;
import java.util.stream.Collectors;
import lotto.model.Lotto;
import lotto.model.Rank;
import lotto.model.Result;

public final class OutputView {
    private static final DecimalFormat DF = new DecimalFormat("#,##0.0");

    private OutputView() {}

    public static void printBought(int count) {
        System.out.println();
        System.out.println(count + "개를 구매했습니다.");
    }

    public static void printTickets(List<Lotto> tickets) {
        for (Lotto lotto : tickets) {
            String formatted = lotto.numbers().stream()
                    .sorted()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", ", "[", "]"));
            System.out.println(formatted);
        }
    }

    public static void printStats(Result result, double roiPercent) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.println("3개 일치 (5,000원) - " + result.countOf(Rank.FIFTH) + "개");
        System.out.println("4개 일치 (50,000원) - " + result.countOf(Rank.FOURTH) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + result.countOf(Rank.THIRD) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + result.countOf(Rank.SECOND) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + result.countOf(Rank.FIRST) + "개");
        System.out.println("총 수익률은 " + DF.format(roiPercent) + "%입니다.");
    }

    public static void printError(String message) {
        System.out.println(message);
    }
}
