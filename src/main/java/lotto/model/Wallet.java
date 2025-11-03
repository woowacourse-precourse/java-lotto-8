package lotto.model;

import lotto.validator.WalletValidator;

public class Wallet {
    private final Long amount;

    private Wallet(Long amount) {
        this.amount = amount;
    }

    public static Wallet of(final String amountInput) {
        WalletValidator.getInstance().validate(amountInput);
        return new Wallet(Long.parseLong(amountInput));
    }

    public Long getAmount() {
        return amount;
    }
}
