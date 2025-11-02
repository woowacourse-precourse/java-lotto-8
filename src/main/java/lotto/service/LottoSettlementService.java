package lotto.service;

import java.util.EnumMap;
import lotto.domain.Rank;
import java.util.Map;

public class LottoSettlementService {

    public long calculateTotalReward(Map<Rank, Integer> rankCounts) {
        return rankCounts.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getReward() * entry.getValue())
                .sum();
    }

    public double calculateYield(long purchaseAmount, long totalReward) {
        if (purchaseAmount <= 0) {
            return 0.0;
        }
        return Math.round(((double) totalReward / purchaseAmount) * 100) / 100.0;
    }

    public Map<Rank, Integer> createEmptyRankCounts() {
        Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            counts.put(rank, 0);
        }
        return counts;
    }
}
