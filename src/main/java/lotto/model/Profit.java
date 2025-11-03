package lotto.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;

public final class Profit {
    private final long totalPrize;
    private final int spent;

    private Profit(long totalPrize, int spent) {
        this.totalPrize = totalPrize;
        this.spent = spent;
    }

    public static Profit of(Map<LottoRank, Integer> counts, int spent) {
        long sum = counts.entrySet().stream()
                .mapToLong(e -> (long) e.getKey().getPrize() * e.getValue())
                .sum();
        return new Profit(sum, spent);
    }

    public double ratePercent() {
        if (spent == 0) return 0.0;
        BigDecimal r = BigDecimal.valueOf(totalPrize)
                .divide(BigDecimal.valueOf(spent), 6, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100));
        return r.setScale(1, RoundingMode.HALF_UP).doubleValue();
    }

    public long totalPrize() { return totalPrize; }
    public int spent() { return spent; }
}
