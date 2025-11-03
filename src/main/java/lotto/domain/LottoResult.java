package lotto.domain;

import java.util.List;

public class LottoResult {
    private final double interestRate;
    private final List<Rank> ranks;

    public LottoResult(double interestRate, List<Rank> ranks) {
        this.interestRate = interestRate;
        this.ranks = ranks;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getCountByRank(Rank rank) {
        return (int) ranks.stream()
                .filter(r -> r == rank)
                .count();
    }
}
