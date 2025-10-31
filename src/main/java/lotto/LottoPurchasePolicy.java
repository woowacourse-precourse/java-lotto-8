package lotto;

import lotto.exception.InsufficientAmountException;
import lotto.exception.NotMultipleOfLottoPriceException;

public final class LottoPurchasePolicy {

    private final int lottoPrice;

    public LottoPurchasePolicy(int lottoPrice) {
        this.lottoPrice = lottoPrice;
    }

    public int calculatePurchasableCount(int amount) {
        validateAmount(amount);
        return calcPurchasableCount(amount);
    }

    private void validateAmount(int amount) {
        if (amount % lottoPrice != 0) {
            throw new NotMultipleOfLottoPriceException(lottoPrice);
        }
        if (amount < lottoPrice) {
            throw new InsufficientAmountException(lottoPrice);
        }
    }

    private int calcPurchasableCount(int amount) {
        return amount / this.lottoPrice;
    }
}
