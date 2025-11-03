package lotto.model;

import java.util.Map;

public class Statistics {
    private final Map<Rank, Integer> result;
    private final int purchaseAmount;

    public Statistics(Map<Rank, Integer> result, int purchaseAmount) {
        this.result = result;
        this.purchaseAmount = purchaseAmount;
    }

    public double calculateProfitRate() {
        long totalPrize = result.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getPrize() * entry.getValue())
                .sum();
        double rate = (double) totalPrize / purchaseAmount * 100;
        return Math.round(rate * 10) / 10.0; // 소수점 둘째 자리 반올림
    }

    public Map<Rank, Integer> getResult() {
        return result;
    }
}
