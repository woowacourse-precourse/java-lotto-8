package lotto.domain;

public class LottoPurchase {
    private static final int LOTTO_PRICE_UNIT = 1000;

    private final int count;

    public LottoPurchase(int purchaseMoney) {
        validateMinPrice(purchaseMoney);
        this.count = calculatePurchaseCount(purchaseMoney);
    }

    private int calculatePurchaseCount(int purchaseMoney) {
        return purchaseMoney / LOTTO_PRICE_UNIT;
    }

    private void validateMinPrice(int purchaseMoney) {
        if (purchaseMoney < LOTTO_PRICE_UNIT) {
            throw new IllegalArgumentException("[ERROR] 로또 최소 구입 금액은 1000원 입니다.");
        }
    }
}
