package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class LottoResult {

    private static final int RETURN_RATE_PERCENTAGE = 100;
    private final Map<Rank, Integer> rankCounts;

    public LottoResult() {
        this.rankCounts = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            this.rankCounts.put(rank, 0);
        }
    }

    public void recordWinning(Rank rank) {
        rankCounts.put(rank, rankCounts.get(rank) + 1);
    }

    public Map<Rank, Integer> getStatistics() {
        return rankCounts;
    }

    public double calculateReturnRate(Money purchaseMoney) {
        long totalPrize = 0;
        for (Map.Entry<Rank, Integer> entry : rankCounts.entrySet()) {
            totalPrize += (long) entry.getKey().getPrizeMoney() * entry.getValue();
        }
        return (double) totalPrize / purchaseMoney.getAmount() * RETURN_RATE_PERCENTAGE;
    }
}
