package lotto.domain;

import java.util.Map;

public class LottoResult {
    private final Map<Rank, Integer> resultMap;
    private final int purchaseAmount;

    public LottoResult(Map<Rank, Integer> resultMap, int purchaseAmount) {
        this.resultMap = resultMap;
        this.purchaseAmount = purchaseAmount;
    }

    public double calculateProfitRate() {
        // 등수별 상금 * 당첨 횟수의 총합 계산
        long totalPrize = resultMap.entrySet().stream()
                .mapToLong(entry -> entry.getKey().getPrize() * entry.getValue())
                .sum();

        // 수익률 = (총 상금 ÷ 구입금액) * 100
        double profitRate = (double) totalPrize / purchaseAmount * 100;

        return Math.round(profitRate * 10) / 10.0;
    }

    public Map<Rank, Integer> getResultMap() {
        return resultMap;
    }
}
