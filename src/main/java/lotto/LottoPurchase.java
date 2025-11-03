package lotto;

public class LottoPurchase {

    private static final int LOTTO_PRICE = 1000;
    private final int amount;

    public LottoPurchase(int amount) {
        validate(amount);
        this.amount = amount;
    }

    public int getCount() {
        return amount / LOTTO_PRICE;
    }

    private void validate(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 1,000원 이상이어야 합니다.");
        }
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 1,000원 단위여야 합니다.");
        }
    }
}