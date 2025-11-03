package lotto.domain;

import java.util.Map;

public record LottoResults(Map<LottoRank, Integer> results) {
    private static final double RATE = 100.0;

    public long calculateTotalPrize() {
        long totalPrize = 0;

        for (Map.Entry<LottoRank, Integer> entry : results.entrySet()) {
            LottoRank rank = entry.getKey();
            int count = entry.getValue();
            totalPrize += (long) rank.getPrizeMoney() * count;
        }
        return totalPrize;
    }

    public double calculateProfitRate(int amount) {
        long totalPrize = this.calculateTotalPrize();
        if (amount == 0) {
            return 0.0;
        }
        return (double) totalPrize / amount * RATE;
    }
}
