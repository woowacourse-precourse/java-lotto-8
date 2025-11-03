package lotto.service;

import lotto.domain.Rank;

import java.util.Map;

public final class ProfitCalculator {
    private ProfitCalculator() {
    }

    public static long totalPrize(final Map<Rank, Integer> counts) {
        long total = 0L;
        for (Rank rank : counts.keySet()) {
            int count = counts.getOrDefault(rank, 0);
            if (count <= 0) {
                continue;
            }
            total += rank.prize() * count;
        }
        return total;
    }
}
