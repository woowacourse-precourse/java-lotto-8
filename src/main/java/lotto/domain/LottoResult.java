package lotto.domain;

import java.util.*;

public class LottoResult {
    private final Map<Rank, Integer> result;

    public LottoResult() {
        this.result = new EnumMap<>(Rank.class);
        initializeResult();
    }

    private void initializeResult() {
        for (Rank rank : Rank.values()) {
            if (rank != Rank.NONE) {
                result.put(rank, 0);
            }
        }
    }

    public void addRank(Rank rank) {
        if (rank == Rank.NONE) {
            return;
        }
        result.put(rank, result.get(rank) + 1);
    }

    public int getCount(Rank rank) {
        return result.getOrDefault(rank, 0);
    }

    public double calculateProfitRate(int totalInvestment) {
        long totalPrize = calculateTotalPrize();
        return (double) totalPrize / totalInvestment * 100;
    }

    private long calculateTotalPrize() {
        long totalPrize = 0;
        for (Map.Entry<Rank, Integer> entry : result.entrySet()) {
            totalPrize += (long) entry.getKey().getPrizeMoney() * entry.getValue();
        }
        return totalPrize;
    }
}



