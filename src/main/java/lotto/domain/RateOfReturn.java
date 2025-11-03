package lotto.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class RateOfReturn {
    private static final int PERCENTAGE_MULTIPLIER = 100;
    private static final int ROUNDING_SCALE = 1;
    private static final int DIVISION_SCALE = 10;
    private static final int ZERO_PURCHASE_AMOUNT = 0;
    private static final double ZERO_RATE_OF_RETURN = 0.0;

    public static double calculate(long totalPrize, int purchaseAmount) {
        if (purchaseAmount == ZERO_PURCHASE_AMOUNT) {
            return ZERO_RATE_OF_RETURN;
        }
        BigDecimal rate = BigDecimal.valueOf(totalPrize)
                .divide(BigDecimal.valueOf(purchaseAmount), DIVISION_SCALE, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(PERCENTAGE_MULTIPLIER));
        return roundToFirstDecimal(rate);
    }

    private static double roundToFirstDecimal(BigDecimal value) {
        return value.setScale(ROUNDING_SCALE, RoundingMode.HALF_UP)
                .doubleValue();
    }
}

