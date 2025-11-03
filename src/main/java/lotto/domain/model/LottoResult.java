package lotto.domain.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoResult {

    // map -> key:상금 , value:개수
    private final Map<Long, Integer> rankCounts;

    // 이익률
    private final String profitRate;

    private long ticketCount;

    public String getProfitRate() {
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

    private String calculateProfitRate(List<RankCount> rankCounts, long ticketCount) {
        long purchaseAmount = ticketCount * 1000;

        long totalPrize = 0;
        for (RankCount rc : rankCounts) {
            totalPrize += (long) rc.rankRule().getPrize() * rc.count();
        }

        double rawRate = ((double) totalPrize / purchaseAmount) * 100.0;

        // 반올림 (둘째 자리까지)
        double roundedRate = Math.round(rawRate * 100.0) / 100.0;

        // 출력 형식: 소수점 한자리면 1자리만, 아니면 2자리까지
        if (roundedRate * 10 % 1 == 0) {
            return String.format("%.1f", roundedRate);  // 예: 62.5
        } else {
            return String.format("%.2f", roundedRate);  // 예: 62.53
        }
    }


}
