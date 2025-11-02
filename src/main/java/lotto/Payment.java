package lotto;

import lotto.constant.ErrorMessage;
import lotto.parser.InputParser;

public class Payment {
    private static final int LOTTO_PRICE = 1000;
    private final int amount;
    
    public Payment(int amount) {
        validate(amount);
        this.amount = amount;
    }
    
    private void validate(int amount) {
        validateMinimum(amount);
        validateUnit(amount);
    }
    
    private void validateMinimum(int amount) {
        if (amount < LOTTO_PRICE) {
            throw new IllegalArgumentException(ErrorMessage.PURCHASE_MINIMUM_AMOUNT.getMessage());
        }
    }
    
    private void validateUnit(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ErrorMessage.PURCHASE_INVALID_AMOUNT.getMessage());
        }
    }

    public int getAmount() {
        return amount;
    }
    
    public int getLottoCount() {
        return amount / LOTTO_PRICE;
    }
}