package lotto.common.util;

import static lotto.common.constants.ErrorMessage.ERROR_PURCHASE_NOT_ZERO;
import static lotto.common.constants.LottoConstant.SCALE_DECIMAL;
import static lotto.common.exception.ExceptionFactory.illegalArgumentException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import lotto.common.constants.ErrorMessage;

public final class ProfitCalculator {

    private ProfitCalculator() {}

    public static String calculate(int totalPrize, int purchaseAmount) {
        validateAmount(purchaseAmount);
        BigDecimal percent = roundProfitPercent(BigDecimal.valueOf(totalPrize), BigDecimal.valueOf(purchaseAmount));

        return addPercentSign(percent);
    }

    private static void validateAmount(int purchaseAmount) {
        if (purchaseAmount == 0) {
            throw illegalArgumentException(ERROR_PURCHASE_NOT_ZERO);
        }
    }

    private static BigDecimal roundProfitPercent(BigDecimal totalPrize, BigDecimal purchaseAmount) {
        return totalPrize
                .multiply(BigDecimal.valueOf(100))
                .divide(purchaseAmount, SCALE_DECIMAL, RoundingMode.HALF_UP);
    }

    private static String addPercentSign(BigDecimal percent) {
        return percent.toPlainString() + "%";
    }
}
