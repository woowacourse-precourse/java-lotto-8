package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class LottoResult {
    private final Map<Rank, Integer> lottoResult;
    private final int purchaseAmount;

    public LottoResult(Map<Rank, Integer> lottoResult, int purchaseAmount) {
        this.lottoResult = lottoResult;
        this.purchaseAmount = purchaseAmount;
    }

    public Profit calculateProfit() {
        return Profit.of(getTotalPrize(), purchaseAmount);
    }

    private long getTotalPrize() {
        return lottoResult.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getPrize() * entry.getValue())
                .sum();
    }

    public Map<Rank, Integer> getRankCounts() {
        return new EnumMap<>(lottoResult);
    }
}
