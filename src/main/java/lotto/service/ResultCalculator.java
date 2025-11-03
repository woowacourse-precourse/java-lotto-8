package lotto.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import lotto.Lotto;
import lotto.domain.WinningNumbers;
import lotto.type.Rank;

public final class ResultCalculator {
    public Map<Rank, Long> tally(List<Lotto> tickets, WinningNumbers winning) {
        Map<Rank, Long> result = new EnumMap<>(Rank.class);
        for (Lotto t : tickets) {
            int m = winning.matchedCount(t);
            boolean b = m == 5 && winning.bonusMatched(t);
            Optional<Rank> r = Rank.of(m, b);
            if (r.isEmpty()) continue;
            result.merge(r.get(), 1L, Long::sum);
        }
        return result;
    }

    public long totalPrize(Map<Rank, Long> tally) {
        long sum = 0L;
        for (Map.Entry<Rank, Long> e : tally.entrySet()) sum += e.getKey().prize() * e.getValue();
        return sum;
    }

    public String yieldPercent(long totalPrize, long paid) {
        if (paid <= 0) return "0.0%";
        BigDecimal p = BigDecimal.valueOf(totalPrize);
        BigDecimal q = BigDecimal.valueOf(paid);
        BigDecimal pct = p.divide(q, 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100))
                .setScale(1, RoundingMode.HALF_UP);
        return pct.toPlainString() + "%";
    }
}
