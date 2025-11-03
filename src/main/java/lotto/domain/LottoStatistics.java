package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class LottoStatistics {
    private static final int PERCENTAGE_MULTIPLIER = 100;
    private static final int ROUNDING_SCALE = 10;
    private static final double ROUNDING_DIVISOR = 10.0;
    private static final int INITIAL_COUNT = 0;

    private final Map<Rank, Integer> rankCounts;

    public LottoStatistics(LottoTickets lottoTickets, WinningNumbers winningNumbers, BonusNumber bonusNumber) {
        this.rankCounts = calculateRankCounts(lottoTickets, winningNumbers, bonusNumber);
    }

    private Map<Rank, Integer> calculateRankCounts(LottoTickets lottoTickets, WinningNumbers winningNumbers, BonusNumber bonusNumber) {
        Map<Rank, Integer> rankCountMap = initializeRankCounts();
        lottoTickets.calculateRankForEachLotto(winningNumbers, bonusNumber, rankCountMap);
        return rankCountMap;
    }

    private Map<Rank, Integer> initializeRankCounts() {
        Map<Rank, Integer> rankCountMap = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            rankCountMap.put(rank, INITIAL_COUNT);
        }
        return rankCountMap;
    }

    public void forEachRank(RankProcessor processor) {
        for (Map.Entry<Rank, Integer> entry : rankCounts.entrySet()) {
            processor.process(entry.getKey(), entry.getValue());
        }
    }

    public int getCountByRank(Rank rank) {
        return rankCounts.getOrDefault(rank, 0);
    }

    @FunctionalInterface
    public interface RankProcessor {
        void process(Rank rank, int count);
    }

    public long calculateTotalPrize() {
        long totalPrize = 0;
        for (Map.Entry<Rank, Integer> entry : rankCounts.entrySet()) {
            totalPrize += entry.getKey().getPrize() * entry.getValue();
        }
        return totalPrize;
    }

    public double calculateProfitRate(int purchaseAmount) {
        long totalPrize = calculateTotalPrize();
        double profitRate = (double) totalPrize / purchaseAmount * PERCENTAGE_MULTIPLIER;
        return Math.round(profitRate * ROUNDING_SCALE) / ROUNDING_DIVISOR;
    }
}

