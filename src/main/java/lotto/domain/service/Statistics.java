package lotto.domain.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.Map;

import lotto.domain.model.Money;
import lotto.domain.model.Rank;

public final class Statistics {
    private static final String MSG_NULL = "집계 또는 구매금액이 null일 수 없습니다.";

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
        long sum = 0L;
        for (Rank r : Rank.values()) {
            sum += r.prize() * (long) counts.get(r);
        }
        return sum;
    }

    /**
     * 수익률(%) = 총 상금 / 구매 금액 × 100
     * 스케일 1(소수 첫째 자리), 둘째 자리에서 HALF_UP 반올림.
     */
    public BigDecimal yieldPercent() {
        long spent = purchase.value();
        if (spent == 0L) {
            return BigDecimal.ZERO.setScale(1, RoundingMode.HALF_UP);
        }
        return BigDecimal.valueOf(totalPrize())
                .multiply(BigDecimal.valueOf(100))
                .divide(BigDecimal.valueOf(spent), 1, RoundingMode.HALF_UP);
    }

    private static int defaultZero(Integer v) {
        return v == null ? 0 : v;
    }
}
