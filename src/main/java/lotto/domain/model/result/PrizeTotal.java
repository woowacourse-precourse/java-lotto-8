package lotto.domain.model.result;

import lotto.domain.rule.Rank;

import java.util.Map;

public class PrizeTotal {
    private final long amount;

    private PrizeTotal(long amount) {
        this.amount = amount;
    }

    public static PrizeTotal from(Map<Rank, Long> counts) {
        long total = counts.entrySet().stream()
                .mapToLong(e -> e.getKey().getPrize() * e.getValue())
                .sum();
        return new PrizeTotal(total);
    }

    public long getAmount() {
        return amount;
    }
}
