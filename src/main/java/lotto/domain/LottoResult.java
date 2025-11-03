package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {

    private static final int PERCENTAGE_MULTIPLIER = 100;

    private final Map<Rank, Integer> rankCounts;

    public LottoResult(List<Lotto> lottos, WinningNumbers winningNumbers) {
        this.rankCounts = new EnumMap<>(Rank.class);
        initializeRankCounts();
        calculateResults(lottos, winningNumbers);
    }

    private void initializeRankCounts() {
        for (Rank rank : Rank.values()) {
            rankCounts.put(rank, 0);
        }
    }

    private void calculateResults(List<Lotto> lottos, WinningNumbers winningNumbers) {
        for (Lotto lotto : lottos) {
            Rank rank = winningNumbers.match(lotto);
            incrementRankCount(rank);
        }
    }

    private void incrementRankCount(Rank rank) {
        rankCounts.put(rank, rankCounts.get(rank) + 1);
    }

    public int getCountByRank(Rank rank) {
        return rankCounts.getOrDefault(rank, 0);
    }

    public double calculateProfitRate(int purchaseAmount) {
        long totalPrize = calculateTotalPrize();
        return (double) totalPrize / purchaseAmount * PERCENTAGE_MULTIPLIER;
    }

    private long calculateTotalPrize() {
        return rankCounts.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getPrize() * entry.getValue())
                .sum();
    }
}