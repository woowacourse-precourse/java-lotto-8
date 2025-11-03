package lotto.domain;

import lotto.Lotto;

import java.util.EnumMap;
import java.util.Map;

public class LottoStatistics {
    private final Map<Rank, Integer> rankCounts;

    public LottoStatistics(LottoTickets lottoTickets, WinningNumbers winningNumbers, BonusNumber bonusNumber) {
        this.rankCounts = calculateRankCounts(lottoTickets, winningNumbers, bonusNumber);
    }

    private Map<Rank, Integer> calculateRankCounts(LottoTickets lottoTickets, WinningNumbers winningNumbers, BonusNumber bonusNumber) {
        Map<Rank, Integer> counts = initializeRankCounts();
        for (Lotto lotto : lottoTickets.getLottos()) {
            Rank rank = lotto.determineRank(winningNumbers.getLotto(), bonusNumber.getNumber());
            counts.put(rank, counts.get(rank) + 1);
        }
        return counts;
    }

    private Map<Rank, Integer> initializeRankCounts() {
        Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            counts.put(rank, 0);
        }
        return counts;
    }

    public Map<Rank, Integer> getRankCounts() {
        return rankCounts;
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
        double profitRate = (double) totalPrize / purchaseAmount * 100;
        return Math.round(profitRate * 10) / 10.0;
    }
}

