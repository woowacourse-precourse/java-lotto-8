package lotto;

import static lotto.AmountInputFormatUtil.DIVIDE_SCALE_POINT;

public class LottoPurchaseCalculator {

    public static int calculate(int amount) {
        int purchasedLottoCount = amount / DIVIDE_SCALE_POINT;
        return purchasedLottoCount;
    }
}
