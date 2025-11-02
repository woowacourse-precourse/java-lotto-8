package lotto.domain.service;

import java.util.Map;
import lotto.domain.model.LottoPurchaseAmount;
import lotto.domain.model.Rank;
import lotto.util.LottoConstants;

public class PrizeCalculator {

    public double calculateProfitRate(Map<Rank, Integer> rankCounts, LottoPurchaseAmount purchaseAmount) {
        long totalPrize = rankCounts.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getPrize() * entry.getValue())
                .sum();

        double rate = (double) totalPrize / purchaseAmount.value() * LottoConstants.PERCENT;
        return Math.round(rate * LottoConstants.PROFIT_SCALE) / (double) LottoConstants.PROFIT_SCALE;
    }
}
