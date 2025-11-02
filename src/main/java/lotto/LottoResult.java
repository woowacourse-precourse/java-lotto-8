package lotto;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {
    private final List<Rank> ranks;
    private final PurchaseAmount purchaseAmount;

    public LottoResult(List<Rank> ranks, PurchaseAmount purchaseAmount) {
        this.ranks = ranks;
        this.purchaseAmount = purchaseAmount;
    }

    public Map<Rank, Long> getRankCounts() {
        Map<Rank, Long> rankCounts = new EnumMap<>(Rank.class);

        for (Rank rank : Rank.values()) {
            rankCounts.put(rank, 0L);
        }

        for (Rank rank : ranks) {
            rankCounts.put(rank, rankCounts.get(rank) + 1);
        }

        return rankCounts;
    }

    private long getTotalPrize() {
        return ranks.stream()
                .reduce(0L,
                        (total, rank) -> rank.addPrize(total),
                        Long::sum);
    }

    public double getRateOfReturn() {
        long totalPrize = getTotalPrize();
        double rateOfReturn = purchaseAmount.calculateRateOfReturn(totalPrize);
        return Math.round(rateOfReturn * 10) / 10.0;
    }
}
