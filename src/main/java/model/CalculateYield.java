package model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculateYield {
    static double calculateYield(long investment,long prize){
        BigDecimal inv   = BigDecimal.valueOf(investment);
        BigDecimal finalAmt = BigDecimal.valueOf(prize);

        BigDecimal yield = finalAmt.subtract(inv)
                .divide(inv, 6, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100))
                .setScale(2, RoundingMode.HALF_UP);

        return yield.doubleValue();
    }
}
