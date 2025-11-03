package lotto;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.Map;

public class Result {
    private final Map<Rank, Integer> count;

    private Result(Map<Rank, Integer> count) {
        this.count = new EnumMap<>(count);
        // 누락 등수 0으로 채우기
        for (Rank r : Rank.values()) {
            this.count.putIfAbsent(r, 0);
        }
    }

    public static Result of(Map<Rank, Integer> count) {
        return new Result(count);
    }

    public int countOf(Rank r) {
        return count.getOrDefault(r, 0);
    }

    public long totalPrize() {
        long sum = 0;
        for (Map.Entry<Rank, Integer> e : count.entrySet()) {
            sum += e.getKey().prize() * e.getValue();
        }
        return sum;
    }

    /** "100.0%" 형식, 소수점 한 자리 반올림 */
    public String yieldRate(long purchase) {
        if (purchase <= 0) return "0.0%";
        BigDecimal rate = BigDecimal.valueOf(totalPrize())
                .divide(BigDecimal.valueOf(purchase), 5, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100))
                .setScale(1, RoundingMode.HALF_UP);
        return rate.toPlainString() + "%";
    }

    public Map<Rank, Integer> snapshot() {
        return Map.copyOf(count);
    }
}
