package lotto.service;

import lotto.domain.entity.Statistics;
import lotto.domain.vo.PurchasePrice;

public class ProfitService {

    public double profitRatio(Statistics statistics, PurchasePrice purchasePrice) {
        long totalPrize = statistics.totalPrize();
        double profitRatio = (totalPrize * 100.0) / purchasePrice.getValue();
        return roundToFirstDecimal(profitRatio);
    }

    private double roundToFirstDecimal(double value) {
        return Math.round(value * 10) / 10.0;
    }
}
