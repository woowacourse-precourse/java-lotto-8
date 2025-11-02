package model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculateYield {
    private static final int PRICE_PER_TICKET = 1_000;
    private static final int INTERNAL_SCALE   = 6;
    private static final int OUTPUT_SCALE     = 2;
    private static final int PERCENT = 100;

    public static double calculateYield(int ticketCount,long prize){
        long investment = ticketCount*PRICE_PER_TICKET;

        BigDecimal inv   = BigDecimal.valueOf(investment);
        BigDecimal finalAmt = BigDecimal.valueOf(prize);

        BigDecimal yield = finalAmt.subtract(inv)
                .divide(inv, INTERNAL_SCALE, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(PERCENT))
                .setScale(OUTPUT_SCALE, RoundingMode.HALF_UP);

        return yield.doubleValue();
    }
}
