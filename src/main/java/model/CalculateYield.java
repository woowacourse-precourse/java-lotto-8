package model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import lotto.LottoStaticNumber;

public class CalculateYield {
    public static double calculateYield(int ticketCount, long prize) {
        long investment = ticketCount * LottoStaticNumber.PRICE_PER_TICKET.value();

        BigDecimal inv = BigDecimal.valueOf(investment);
        BigDecimal finalAmt = BigDecimal.valueOf(prize);

        BigDecimal yield = finalAmt.divide(inv, LottoStaticNumber.LOTTO_SIZE.value(), RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(LottoStaticNumber.PERCENTAGE.value()))
                .setScale(LottoStaticNumber.ROUND_SCALE.value(), RoundingMode.HALF_UP);

        return yield.doubleValue();
    }
}
