package lotto.domain;

import lotto.global.constant.LottoConstant;
import lotto.global.constant.message.ErrorMessage;

public class Money {
    private final int amount;

    public Money(int amount) {
        validate(amount);
        this.amount = amount;
    }

    private void validate(int amount) {
        validatePositive(amount);
        validateUnit(amount);
    }

    private void validatePositive(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(ErrorMessage.NEGATIVE_OR_ZERO_AMOUNT.getText());
        }
    }

    private void validateUnit(long amount) {
        if (amount % LottoConstant.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PURCHASE_AMOUNT.getText());
        }
    }

    public int getAmount() {
        return amount;
    }

    public int getQuantity() {
        return amount / LottoConstant.LOTTO_PRICE;
    }
}
