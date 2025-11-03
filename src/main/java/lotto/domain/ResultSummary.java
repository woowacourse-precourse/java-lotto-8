package lotto.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
public class ResultSummary {
    private final EnumMap<Rank, Integer> counts = new EnumMap<>(Rank.class);


    public ResultSummary() { initCounts(); }


    private void initCounts() {
        for (Rank r : Rank.values()) counts.put(r, 0);
    }


    public void add(Rank rank) { counts.put(rank, counts.get(rank) + 1); }
    public int count(Rank rank) { return counts.get(rank); }


    public long totalPrize() {
        return counts.entrySet().stream()
                .mapToLong(e -> e.getKey().prize() * e.getValue())
                .sum();
    }


    public String yieldPercent(long spent) {
        if (spent <= 0) return "0.0%";
        BigDecimal gain = new BigDecimal(totalPrize());
        BigDecimal base = new BigDecimal(spent);
        BigDecimal ratio = gain.multiply(BigDecimal.valueOf(100))
                .divide(base, 1, RoundingMode.HALF_UP);
        return ratio.stripTrailingZeros().toPlainString() + "%";
    }


    public EnumMap<Rank, Integer> counts() { return new EnumMap<>(counts); }
}
