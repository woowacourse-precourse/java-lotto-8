package lotto.view;

import lotto.Lotto;
import lotto.domain.Rank;

import java.util.*;

public final class OutputView {
    private OutputView() {}

    public static void printBought(int count, List<Lotto> tickets) {
        System.out.println();
        System.out.println(count + "개를 구매했습니다.");
        for (Lotto t : tickets) System.out.println(t);
        System.out.println();
    }

    public static void printStatistics(Map<Rank, Integer> stats, long totalPrize, int spent) {
        System.out.println("당첨 통계");
        System.out.println("---");
        printLine(stats, Rank.FIFTH);
        printLine(stats, Rank.FOURTH);
        printLine(stats, Rank.THIRD);
        printLine(stats, Rank.SECOND);
        printLine(stats, Rank.FIRST);
        double rate = spent == 0 ? 0.0 : (double) totalPrize / spent * 100.0;
        System.out.printf("총 수익률은 %.1f%%입니다.%n", Math.round(rate * 10.0) / 10.0);
    }

    private static void printLine(Map<Rank, Integer> stats, Rank rank) {
        int cnt = stats.getOrDefault(rank, 0);
        System.out.println(rank.message() + " - " + cnt + "개");
    }
}