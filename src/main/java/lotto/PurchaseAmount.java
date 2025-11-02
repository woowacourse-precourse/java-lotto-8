package lotto;

public class PurchaseAmount {
    private static final int LOTTO_UNIT_PRICE = 1000;
    private final int amount;

    public PurchaseAmount(int amount) {
        validateAmount(amount);
        this.amount = amount;
    }

    private void validateAmount(int amount) {
        validatePositive(amount);
        validateUnit(amount);
    }

    private void validatePositive(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 1원 이상이어야 합니다.");
        }
    }

    private void validateUnit(int amount) {
        if (amount % LOTTO_UNIT_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    public int calculateLottoCount() {
        return amount / LOTTO_UNIT_PRICE;
    }

    public double calculateRateOfReturn(long totalPrize) {
        return (double) totalPrize / amount * 100;
    }
}
