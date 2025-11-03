package lotto;

import java.util.EnumMap;
import java.util.Map;

public class LottoResult {

    private final Map<Rank, Integer> resultCounts;

    public LottoResult() {
        this.resultCounts = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            resultCounts.put(rank, 0);
        }
    }

    public void addResult(Rank rank) {
        resultCounts.put(rank, resultCounts.get(rank) + 1);
    }

    public int getCount(Rank rank) {
        return resultCounts.get(rank);
    }

    private double calculateTotalPrize() {
        double totalPrize = 0;
        for (Rank rank : resultCounts.keySet()) {
            totalPrize += (double) rank.getPrizeMoney() * resultCounts.get(rank);
        }
        return totalPrize;
    }

    public double calculateRateOfReturn(int purchaseAmount) {
        double totalPrize = calculateTotalPrize();
        if (purchaseAmount == 0) {
            return 0.0;
        }

        double rate = (totalPrize / purchaseAmount) * 100.0;
        return Math.round(rate * 10.0) / 10.0;
    }
}