package lotto.domain;

import java.util.Collections;
import java.util.Map;
import lotto.util.LottoConverter;

public class LottoResult {

    private final Map<Rank, Integer> statistics;

    private static final double INITIAL_RATE = 0.0;
    private static final long INITIAL_PRIZE = 0L;
    private static final int ZERO_AMOUNT = 0;

    public LottoResult(Map<Rank, Integer> statistics) {
        this.statistics = statistics;
    }

    public Map<Rank, Integer> getStatistics() {
        return Collections.unmodifiableMap(statistics);
    }

    public double calculateProfitRate(int purchaseAmount) {
        long totalPrize = calculateTotalPrize();
        if (purchaseAmount == ZERO_AMOUNT) {
            return INITIAL_RATE;
        }

        return calculateRawRate(totalPrize, purchaseAmount);
    }

    private double calculateRawRate(long totalPrize, int purchaseAmount) {
        return (double) totalPrize / purchaseAmount * LottoConverter.PERCENTAGE;
    }

    private long calculateTotalPrize() {
        long totalPrize = INITIAL_PRIZE;
        for (Map.Entry<Rank, Integer> entry : statistics.entrySet()) {
            totalPrize += entry.getKey().getPrizeMoney() * entry.getValue();
        }
        return totalPrize;
    }
}