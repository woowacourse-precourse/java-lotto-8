package lotto.domain;

import java.util.Map;

public class PrizeCalculator {
    private final Map<Rank, Integer> matchCountByRank;

    public PrizeCalculator(Map<Rank, Integer> matchCountByRank) {
        this.matchCountByRank = matchCountByRank;
    }

    public int getCount(Rank rank) {
        return matchCountByRank.getOrDefault(rank, 0);
    }

    public Prize calculateTotalPrize() {
        return matchCountByRank.keySet().stream()
                .map(rank -> rank.getPrize().multiply(getCount(rank)))
                .reduce(Prize::add)
                .orElseGet(() -> Prize.from(0));
    }

    public double calculateProfitRate(int puttedAmount) {
        double rate = (double) calculateTotalPrize().getAmount() / puttedAmount * 100;
        return Math.round(rate * 10) / 10.0;
    }
}
