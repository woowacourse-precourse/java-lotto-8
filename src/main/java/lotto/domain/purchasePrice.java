package lotto.domain;

public class purchasePrice {
    private static final int LOTTO_PRICE_UNIT = 1000;

    private final int purchasePrice;

    public purchasePrice(int purchaseMoney) {
        validate(purchaseMoney);
        this.purchasePrice = calculatePurchaseCount(purchaseMoney);
    }

    private int calculatePurchaseCount(int purchaseMoney) {
        return purchaseMoney / LOTTO_PRICE_UNIT;
    }

    private void validate(int purchaseMoney) {
        validateMinPrice(purchaseMoney);
        validateUnit(purchaseMoney);
    }

    private void validateMinPrice(int purchaseMoney) {
        if (purchaseMoney < LOTTO_PRICE_UNIT) {
            throw new IllegalArgumentException("[ERROR] 로또 최소 구입 금액은 1000원 입니다.");
        }
    }

    private void validateUnit(int purchaseMoney) {
        if (purchaseMoney % LOTTO_PRICE_UNIT != 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구매 단위는 1000원 입니다.");
        }
    }

    public int getPurchasePrice() {
        return purchasePrice;
    }
}
