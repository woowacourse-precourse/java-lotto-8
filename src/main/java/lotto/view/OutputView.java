package lotto.view;

import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.Rank;

public final class OutputView {
    private OutputView() {}

    public static void printPurchased(List<Lotto> tickets) {
        System.out.println(tickets.size() + "개를 구매했습니다.");
        for (Lotto l : tickets) {
            System.out.println(l);
        }
        System.out.println();
    }

    public static void printStats(Map<Rank, Integer> stat, int purchaseAmount) {
        System.out.println("당첨 통계");
        System.out.println("---");
        printLine(Rank.FIFTH, stat.getOrDefault(Rank.FIFTH, 0));
        printLine(Rank.FOURTH, stat.getOrDefault(Rank.FOURTH, 0));
        printLine(Rank.THIRD, stat.getOrDefault(Rank.THIRD, 0));
        printLine(Rank.SECOND, stat.getOrDefault(Rank.SECOND, 0));
        printLine(Rank.FIRST, stat.getOrDefault(Rank.FIRST, 0));
        double yield = calcYield(stat, purchaseAmount);
        System.out.printf("총 수익률은 %.1f%%입니다.%n", yield);
    }

    private static void printLine(Rank r, int count) {
        System.out.println(r.message() + " - " + count + "개");
    }

    private static double calcYield(Map<Rank, Integer> stat, int purchaseAmount) {
        long total = stat.entrySet().stream()
                .mapToLong(e -> (long) e.getKey().prize() * e.getValue())
                .sum();
        return (total * 100.0) / purchaseAmount;
    }
}
