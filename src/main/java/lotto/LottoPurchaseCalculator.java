package lotto;

import static lotto.AmountInputFormatUtil.DIVIDE_SCALE_POINT;

public class LottoPurchaseCalculator {

    public static int calculate(String amount) {
        int moneyAmount = Integer.parseInt(amount);
        return moneyAmount / DIVIDE_SCALE_POINT;
    }
}
