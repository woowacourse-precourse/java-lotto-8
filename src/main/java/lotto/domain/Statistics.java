package lotto.domain;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public class Statistics {

    private final Map<Rank, Integer> rankCounts;
    private final BigDecimal profitRate;

    public Statistics(Map<Rank, Integer> rankCounts, BigDecimal profitRate) {
        this.rankCounts = Collections.unmodifiableMap(new EnumMap<>(rankCounts));
        this.profitRate = profitRate;
    }

    public Map<Rank, Integer> getRankCounts() {
        return rankCounts;
    }

    public BigDecimal getProfitRate() {
        return profitRate;
    }
}
