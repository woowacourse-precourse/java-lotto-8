package lotto.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.Map;

public class WinningStatistics {
    private final EnumMap<Rank, Integer> counts;
    private final int purchaseAmount;

    public WinningStatistics(Map<Rank, Integer> counts, int purchaseAmount) {
        this.counts = initializeCounts(counts);
        this.purchaseAmount = purchaseAmount;
    }

    public int getCount(Rank rank) {
        return counts.getOrDefault(rank, 0);
    }

    public long totalPrize() {
        long total = 0;
        for (Rank rank : Rank.winningRanks()) {
            total += (long) getCount(rank) * rank.getPrize();
        }
        return total;
    }

    public BigDecimal profitRate() {
        if (purchaseAmount == 0) {
            return BigDecimal.ZERO.setScale(1, RoundingMode.HALF_UP);
        }
        BigDecimal totalPrize = BigDecimal.valueOf(totalPrize());
        BigDecimal purchase = BigDecimal.valueOf(purchaseAmount);
        BigDecimal rate = totalPrize
                .multiply(BigDecimal.valueOf(100))
                .divide(purchase, 10, RoundingMode.HALF_UP);
        return rate.setScale(1, RoundingMode.HALF_UP);
    }

    private EnumMap<Rank, Integer> initializeCounts(Map<Rank, Integer> counts) {
        EnumMap<Rank, Integer> result = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.winningRanks()) {
            result.put(rank, counts.getOrDefault(rank, 0));
        }
        return result;
    }
}
