package lotto.domain;

import lotto.exception.ErrorCode;

public class LottoMachine {

    private static final int LOTTO_UNIT_PRICE = 1_000;
    private static final int MINIMUM_AMOUNT = LOTTO_UNIT_PRICE;
    private static final int MAXIMUM_AMOUNT = 100_000;

    public Lottos purchaseLottos(int amount) {
        validate(amount);
        int count = amount / LOTTO_UNIT_PRICE;
        return issueLottos(count);
    }

    private void validate(int amount) {
        validateAmountInRange(amount);
        validateNoChange(amount);
    }

    private void validateAmountInRange(int amount) {
        if (amount < MINIMUM_AMOUNT || amount > MAXIMUM_AMOUNT) {
            throw new IllegalArgumentException(ErrorCode.INVALID_LOTTO_PURCHASE_AMOUNT.getMessage());
        }
    }

    private void validateNoChange(int amount) {
        if(amount % LOTTO_UNIT_PRICE != 0) {
            throw new IllegalArgumentException(ErrorCode.INVALID_LOTTO_PURCHASE_AMOUNT.getMessage());
        }
    }

    private Lottos issueLottos(int count) {
        return null;
    }
}
