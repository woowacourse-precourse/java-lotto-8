package lotto.domain;

public class PurchasePrice {
    private static final int LOTTO_PRICE_UNIT = 1000;
    private static final String MIN_PRICE_ERROR = "[ERROR] 로또 최소 구입 금액은 " + LOTTO_PRICE_UNIT + "원 입니다.";
    private static final String PURCHASE_UNIT_ERROR = "[ERROR] 로또 구매 단위는 " + LOTTO_PRICE_UNIT + "원 입니다.";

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
            throw new IllegalArgumentException(MIN_PRICE_ERROR);
        }
    }

    private void validateUnit(int purchasePrice) {
        if (purchasePrice % LOTTO_PRICE_UNIT != 0) {
            throw new IllegalArgumentException(PURCHASE_UNIT_ERROR);
        }
    }

    public int calculateLottoCount() {
        return purchasePrice / LOTTO_PRICE_UNIT;
    }

    public int getPurchasePrice() {
        return purchasePrice;
    }
}
