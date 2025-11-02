package lotto.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class RateOfReturn {
    private static final int PERCENTAGE_MULTIPLIER = 100;
    private static final int ROUNDING_SCALE = 1;

    public static double calculate(long totalPrize, int purchaseAmount) {
        if (purchaseAmount == 0) {
            return 0.0;
        }
        BigDecimal rate = BigDecimal.valueOf(totalPrize)
                .divide(BigDecimal.valueOf(purchaseAmount), 10, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(PERCENTAGE_MULTIPLIER));
        return roundToFirstDecimal(rate);
    }

    private static double roundToFirstDecimal(BigDecimal value) {
        return value.setScale(ROUNDING_SCALE, RoundingMode.HALF_UP)
                .doubleValue();
    }
}

