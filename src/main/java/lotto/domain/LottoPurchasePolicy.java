package lotto.domain;

import lotto.exception.InsufficientAmountException;
import lotto.exception.NotMultipleOfLottoPriceException;

public final class LottoPurchasePolicy {

    private static final int DEFAULT_LOTTO_PRICE = 1000;

    private final int lottoPrice;

    public LottoPurchasePolicy(int lottoPrice) {
        this.lottoPrice = lottoPrice;
    }

    public int calculatePurchasableCount(int amount) {
        validateAmount(amount);
        return calcPurchasableCount(amount);
    }

    public static LottoPurchasePolicy defaultPolicy() {
        return new LottoPurchasePolicy(DEFAULT_LOTTO_PRICE);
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
