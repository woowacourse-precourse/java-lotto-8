package lotto.dto;

import lotto.common.LottoRank;

import java.util.Map;

public class LottoResult {
    private final Map<LottoRank, Integer> statistics;
    private final double profitRate;

    public LottoResult(Map<LottoRank, Integer> statistics, double profitRate) {
        this.statistics = statistics;
        this.profitRate = profitRate;
    }

    public Map<LottoRank, Integer> getStatistics() {
        return statistics;
    }

    public double getProfitRate() {
        return profitRate;
    }
}
