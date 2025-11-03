package lotto.domain.model.result;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ProfitRate {
    private static final int PROFIT_SCALE = 1;
    private static final RoundingMode PROFIT_ROUNDING = RoundingMode.HALF_UP;

    private final BigDecimal percent;

    private ProfitRate(BigDecimal percent) {
        this.percent = percent.setScale(PROFIT_SCALE);
    }

    public static ProfitRate of(long totalPrize, long purchaseAmount) {
        if (purchaseAmount <= 0) {
            return new ProfitRate(BigDecimal.ZERO);
        }
        BigDecimal prize = BigDecimal.valueOf(totalPrize);
        BigDecimal purchase = BigDecimal.valueOf(purchaseAmount);
        BigDecimal percentage = prize
                .multiply(BigDecimal.valueOf(100))
                .divide(purchase, PROFIT_SCALE, PROFIT_ROUNDING);
        return new ProfitRate(percentage);
    }

    public BigDecimal getPercent() {
        return percent;
    }
}
