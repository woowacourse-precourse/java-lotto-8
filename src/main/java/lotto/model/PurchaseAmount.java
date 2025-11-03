package lotto.model;

public class PurchaseAmount {
    private static final int LOTTO_PRICE = 1000;

    private final int value;

    public PurchaseAmount(int value) {
        validatePositive(value);
        validateUnit(value);
        this.value = value;
    }

    public int value() {
        return value;
    }

    public int lottoCount() {
        return value / LOTTO_PRICE;
    }

    private void validatePositive(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException("[ERROR] 구매 금액은 1,000원 이상이어야 합니다.");
        }
    }

    private void validateUnit(int value) {
        if (value % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구매 금액은 1,000원 단위여야 합니다.");
        }
    }
}
