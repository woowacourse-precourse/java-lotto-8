package lotto.domain;

import java.util.Collections;
import java.util.Map;

public class Statistics {

    private final Map<Rank, Integer> results;

    public Statistics(Map<Rank, Integer> results) {
        this.results = results;
    }

    /**
     * 총 구입 금액 대비 수익률을 계산 (소수점 둘째 자리에서 반올림)
     */
    public double calculateProfitRate(int purchaseAmount) {
        long totalPrizeMoney = getTotalPrizeMoney();
        if (purchaseAmount == 0) {
            return 0.0;
        }

        // (총 상금 / 구입금액) * 100
        double rate = ((double) totalPrizeMoney / purchaseAmount) * 100.0;

        // 소수점 둘째 자리에서 반올림
        return Math.round(rate * 10.0) / 10.0;
    }

    private long getTotalPrizeMoney() {
        long totalPrize = 0L;
        for (Map.Entry<Rank, Integer> entry : results.entrySet()) {
            Rank rank = entry.getKey();
            int count = entry.getValue();
            totalPrize += rank.getPrizeMoney() * count;
        }
        return totalPrize;
    }

    /**
     * OutputView가 사용할 당첨 통계 맵 반환
     */
    public Map<Rank, Integer> getResults() { return Collections.unmodifiableMap(results); }
}