package lotto.domain.aggregate;

import java.util.Map;
import java.util.Objects;
import lotto.domain.rule.LottoRank;
import lotto.domain.vo.Money;

public class PurchasedLottosStatistics {
    private final Map<LottoRank, Integer> counts;
    private final Money money;

    public PurchasedLottosStatistics(Map<LottoRank, Integer> counts, Money money) {
        Objects.requireNonNull(counts);
        Objects.requireNonNull(money);
        this.counts = counts;
        this.money = money;
    }

    public long totalPrize() {
        long total = 0L;
        for (Map.Entry<LottoRank, Integer> entry : counts.entrySet()) {
            total += entry.getKey().prize() * entry.getValue();
        }
        return total;
    }

    public double profitRate() {
        long total = totalPrize();
        if (money.value() == 0) {
            return 0.0;
        }

        double rate = (double) total / (double) money.value() * 100.0;
        return Math.round(rate * 10.0) / 10.0;
    }
}
