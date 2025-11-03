package lotto.service;

public class LottoMachine {
    private static final int LOTTO_PRICE = 1000;
    private static final String ERROR_PREFIX = "[ERROR]";

    public int countByAmount(int amount) {
        validateAmount(amount);
        return amount / LOTTO_PRICE;
    }

    private void validateAmount(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + " 금액은 1원 이상이어야 합니다.");
        }
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + " 구매 금액은 1,000원 단위여야 합니다.");
        }
    }
}
