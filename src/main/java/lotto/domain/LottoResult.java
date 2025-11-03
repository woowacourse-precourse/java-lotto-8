package lotto.domain;

import java.util.List;

public class LottoResult {
    private final List<Rank> ranks;
    private final int purchaseAmount;

    public LottoResult(List<Rank> ranks, int purchaseAmount) {
        this.ranks = ranks;
        this.purchaseAmount = purchaseAmount;
    }

    public double getInterestRate() {
        int totalPrize = ranks.stream()
                .mapToInt(Rank::getPrize)
                .sum();
        return (totalPrize / (double) purchaseAmount) * 100;
    }

    public int getCountByRank(Rank rank) {
        return (int) ranks.stream()
                .filter(r -> r == rank)
                .count();
    }
}
