package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class WinningStatistics {
    private final Map<Rank, Integer> statistics;
    private final double profitRate;

    public WinningStatistics(LottoTickets lottoTickets, WinningNumbers winningNumbers, Money purchaseAmount) {
        this.statistics = new EnumMap<>(Rank.class);
        initializeStatistics();
        calculateStatistics(lottoTickets, winningNumbers);
        this.profitRate = calculateProfitRate(purchaseAmount);
    }

    private void initializeStatistics() {
        for (Rank rank : Rank.values()) {
            statistics.put(rank, 0);
        }
    }

    private void calculateStatistics(LottoTickets lottoTickets, WinningNumbers winningNumbers) {
        List<Lotto> tickets = lottoTickets.getTickets();
        for (Lotto ticket : tickets) {
            Rank rank = winningNumbers.match(ticket);
            statistics.put(rank, statistics.get(rank) + 1);
        }
    }

    public int getCount(Rank rank) {
        return statistics.get(rank);
    }

    public long getTotalPrize() {
        long totalPrize = 0;
        for (Rank rank : Rank.values()) {
            totalPrize += (long) rank.getPrize() * statistics.get(rank);
        }
        return totalPrize;
    }

    public double getProfitRate() {
        return profitRate;
    }

    private double calculateProfitRate(Money purchaseAmount) {
        long totalPrize = getTotalPrize();
        return (double) totalPrize / purchaseAmount.getAmount() * 100;
    }
}
