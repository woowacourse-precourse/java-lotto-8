package lotto.domain.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoResult {

    // map -> key:상금 , value:개수
    private final Map<Long, Integer> rankCounts;

    // 이익률
    private final double profitRate;

    private long ticketCount;

    public double getProfitRate() {
        return profitRate;
    }

    public Map<Long, Integer> getRankCounts() {
        return rankCounts;
    }

    public LottoResult(List<RankCount> rankCounts, Long ticketCount) {
        this.rankCounts = toRankCountMap(rankCounts);
        this.profitRate = calculateProfitRate(rankCounts, ticketCount);
    }

    private Map<Long, Integer> toRankCountMap(List<RankCount> rankCounts) {
        Map<Long, Integer> result = new HashMap<>();
        for (RankCount rc : rankCounts) {
            result.put((long) rc.rankRule().getPrize(), rc.count());
        }
        return result;
    }

    private double calculateProfitRate(List<RankCount> rankCounts, long ticketCount) {

        long purchaseAmount = ticketCount * 1000;

        long totalPrize = 0;
        for (RankCount rc : rankCounts) {
            totalPrize += (long) rc.rankRule().getPrize() * rc.count();
        }

        double rawRate = ((double) totalPrize / purchaseAmount) * 100.0;

        return Math.round(rawRate * 100.0) / 100.0;
    }

}
