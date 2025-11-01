package lotto.model;

public class PurchaseAmount {
    private static final int LOTTO_PRICE = 1000;
    private static final int MIN_AMOUNT = 1000;
    
    private final int amount;

    public PurchaseAmount(int amount) {
        validate(amount);
        this.amount = amount;
    }

    private void validate(int amount) {
        validatePositive(amount);
        validateUnit(amount);
    }

    // 구입 금액은 1,000원 이상이어야 함
    private void validatePositive(int amount) {
        if (amount < MIN_AMOUNT) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 이상이어야 합니다.");
        }
    }

    // 구입 금액은 1,000원 단위여야 함
    private void validateUnit(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위로 입력해야 합니다.");
        }
    }

    public int getLottoCount() {
        return amount / LOTTO_PRICE;
    }
}