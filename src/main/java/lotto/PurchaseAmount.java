package lotto;

public class PurchaseAmount {
    private final int amount;

    PurchaseAmount(String input) {
        int amount = validatePositiveNumber(input);
        validateUnit(amount);
        this.amount = amount;
    }

    private int validatePositiveNumber(String input) {
        try {
            int number = Integer.parseInt(input);
            if (number <= 0) {
                throw new IllegalArgumentException(ErrorMessage.AMOUNT_NOT_POSITIVE.getMessage());
            }
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.AMOUNT_NOT_NUMERIC.getMessage());
        }
    }

    private void validateUnit(int amount) {
        if (amount % LottoConstants.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ErrorMessage.AMOUNT_INVALID_UNIT.getMessage());
        }
    }

    public int getAmount() {
        return amount;
    }

    public int getLottoCount() {
        return amount / LottoConstants.LOTTO_PRICE;
    }
}
