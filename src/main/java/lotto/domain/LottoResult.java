package lotto.domain;

import java.util.Collections;
import java.util.Map;

public class LottoResult {
    private static final double PERCENTAGE_MULTIPLIER = 100.0;
    private static final double ROUNDING_FACTOR = 10.0;

    private final Map<Rank, Long> winningResults;

    public LottoResult(Map<Rank, Long> winningResults) {
        this.winningResults = Collections.unmodifiableMap(winningResults);
    }

    public long calculateTotalPrize() {
        return winningResults.entrySet().stream()
                .mapToLong(entry ->
                        entry.getKey().getPrizeMoney() * entry.getValue()
                )
                .sum();
    }

    public double calculateProfitRate(Money purchaseAmount) {
        long totalPrize = calculateTotalPrize();
        int amount = purchaseAmount.amount();

        double profitRate = (double) totalPrize / amount * PERCENTAGE_MULTIPLIER;

        return Math.round(profitRate * ROUNDING_FACTOR) / ROUNDING_FACTOR;
    }

    public Map<Rank, Long> getWinningResults() {
        return Collections.unmodifiableMap(winningResults);
    }
}
