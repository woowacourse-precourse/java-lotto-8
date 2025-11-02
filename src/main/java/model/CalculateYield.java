package model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculateYield {
    private static final int PRICE_PER_TICKET = 1_000;

    public static double calculateYield(long investment,int ticketCount){
        long prize = ticketCount * PRICE_PER_TICKET;
        BigDecimal inv   = BigDecimal.valueOf(investment);
        BigDecimal finalAmt = BigDecimal.valueOf(prize);

        BigDecimal yield = finalAmt.subtract(inv)
                .divide(inv, 6, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100))
                .setScale(2, RoundingMode.HALF_UP);

        return yield.doubleValue();
    }
}
