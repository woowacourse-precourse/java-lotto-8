package lotto.domain;

import java.util.Map;

public class LottoResult {

    private final Map<LottoRank, Integer> rankCounts;

    public LottoResult(Map<LottoRank, Integer> rankCounts) {
        this.rankCounts = rankCounts;
    }

    public double calculateProfitRate(PurchaseAmount purchaseAmount) {
        long totalPrize = 0;
        for (LottoRank rank : rankCounts.keySet()) {
            totalPrize += (long) rank.getPrizeMoney() * rankCounts.get(rank);
        }
        return (double) totalPrize / purchaseAmount.getPurchaseAmount() * 100;
    }

    public Map<LottoRank, Integer> getRankCounts() {
        return rankCounts;
    }
}