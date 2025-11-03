package lotto.domain;

import java.text.DecimalFormat;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public class LottoResult {

    private final Map<LottoRank, Integer> statistics;

    public LottoResult() {
        this.statistics = new EnumMap<>(LottoRank.class);
        for (LottoRank rank : LottoRank.values()) {
            statistics.put(rank, 0);
        }
    }

    public void add(LottoRank rank) {
        statistics.put(rank, statistics.get(rank) + 1);
    }

    public String calculateProfitRate(int purchaseAmount) {
        long totalPrize = calculateTotalPrize();

        if (purchaseAmount == 0) {
            return "0.0";
        }

        double profitRate = ((double) totalPrize / purchaseAmount) * 100.0;

        DecimalFormat df = new DecimalFormat("#,##0.0");
        return df.format(profitRate);
    }

    private long calculateTotalPrize() {
        long totalPrize = 0L;

        for (LottoRank rank : statistics.keySet()) {
            totalPrize += (rank.getPrizeMoney() * statistics.get(rank));
        }
        return totalPrize;
    }

    public Map<LottoRank, Integer> getStatistics() {
        return Collections.unmodifiableMap(statistics);
    }
}