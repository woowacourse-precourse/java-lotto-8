package lotto;

public class PurchaseAmount {
    private static final int LOTTO_PRICE = 1000;
    private static final int MINIMUM_AMOUNT = 1000;
    private static final String ERROR_NOT_DIVISIBLE = "[ERROR] 구입 금액은 1,000원 단위로 입력해야 합니다.";
    private static final String ERROR_TOO_SMALL = "[ERROR] 구입 금액은 1,000원 이상이어야 합니다.";

    private final int amount;

    public PurchaseAmount(int amount) {
        validate(amount);
        this.amount = amount;
    }

    private void validate(int amount) {
        if (amount < MINIMUM_AMOUNT) {
            throw new IllegalArgumentException(ERROR_TOO_SMALL);
        }
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ERROR_NOT_DIVISIBLE);
        }
    }

    public int getLottoCount() {
        return amount / LOTTO_PRICE;
    }

    public int getAmount() {
        return amount;
    }
}

