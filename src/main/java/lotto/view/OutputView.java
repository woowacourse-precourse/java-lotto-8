package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Rank;

import java.util.List;
import java.util.Map;

public final class OutputView {
    private OutputView() {}

    public static void printPurchased(List<Lotto> tickets) {
        System.out.println();
        System.out.println(tickets.size() + "개를 구매했습니다.");
        for (Lotto t : tickets) {
            System.out.println(t.numbers());
        }
    }

    public static void printStatistics(Map<Rank, Integer> stats, int purchaseAmount) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");

        for (Rank r : Rank.displayedOrder()) {
            System.out.println(r.label() + " - " + stats.get(r) + "개");
        }

        long totalPrize = 0L;
        for (Rank r : Rank.values()) {
            totalPrize += (long) r.prize() * stats.get(r);
        }

        double rate = purchaseAmount == 0 ? 0.0 : (totalPrize * 100.0) / purchaseAmount;
        double rounded = Math.round(rate * 10.0) / 10.0;

        System.out.println("총 수익률은 " + String.format("%.1f", rounded) + "%입니다.");
    }
}