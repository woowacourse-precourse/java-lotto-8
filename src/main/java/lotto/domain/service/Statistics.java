package lotto.domain.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.Map;

import lotto.domain.model.Money;
import lotto.domain.model.Rank;

public final class Statistics {
    private static final String MSG_NULL = "집계 또는 구매금액이 null일 수 없습니다.";
    private static final String MSG_OVERFLOW = "상금 계산 중 오버플로우가 발생했습니다.";
    private static final BigDecimal HUNDRED = BigDecimal.valueOf(100);

    private final EnumMap<Rank, Integer> counts; // 모든 Rank 포함(0 가능), 불변 뷰
    private final Money purchase;

    private Statistics(EnumMap<Rank, Integer> counts, Money purchase) {
        this.counts = counts;
        this.purchase = purchase;
    }

    public static Statistics of(Map<Rank, Integer> input, Money purchase) {
        if (input == null || purchase == null) {
            throw new IllegalArgumentException(MSG_NULL);
        }
        EnumMap<Rank, Integer> map = new EnumMap<>(Rank.class);
        for (Rank r : Rank.values()) {
            map.put(r, defaultZero(input.get(r)));
        }
        return new Statistics(map, purchase);
    }

    public long totalPrize() {
        return safeTotalPrize();
    }

    public BigDecimal yieldPercent() {
        long spent = purchase.value();
        if (spent == 0L) {
            return BigDecimal.ZERO.setScale(1, RoundingMode.HALF_UP);
        }

        return BigDecimal.valueOf(totalPrize())
                .multiply(HUNDRED)
                .divide(BigDecimal.valueOf(spent), 1, RoundingMode.HALF_UP);
    }

    private long safeTotalPrize() {
        long sum = 0L;
        try {
            for (Rank r : Rank.values()) {
                int c = counts.get(r);
                long add = Math.multiplyExact(r.prize(), (long) c);
                sum = Math.addExact(sum, add);
            }
            return sum;
        } catch (ArithmeticException ex) {
            throw new IllegalStateException(MSG_OVERFLOW, ex);
        }
    }

    private static int defaultZero(Integer v) {
        return v == null ? 0 : v;
    }
}
