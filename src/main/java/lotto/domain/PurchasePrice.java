package lotto.domain;

public class PurchasePrice {
    private static final int LOTTO_PRICE_UNIT = 1000;

    private final int purchasePrice;

    public PurchasePrice(int purchasePrice) {
        validate(purchasePrice);
        this.purchasePrice = purchasePrice;
    }

    private void validate(int purchasePrice) {
        validateMinPrice(purchasePrice);
        validateUnit(purchasePrice);
    }

    private void validateMinPrice(int purchasePrice) {
        if (purchasePrice < LOTTO_PRICE_UNIT) {
            throw new IllegalArgumentException("[ERROR] 로또 최소 구입 금액은 1000원 입니다.");
        }
    }

    private void validateUnit(int purchasePrice) {
        if (purchasePrice % LOTTO_PRICE_UNIT != 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구매 단위는 1000원 입니다.");
        }
    }

    public int calculateLottoCount() {
        return purchasePrice / LOTTO_PRICE_UNIT;
    }

    public int getPurchasePrice() {
        return purchasePrice;
    }
}
