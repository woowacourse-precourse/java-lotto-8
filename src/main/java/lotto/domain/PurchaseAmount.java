package lotto.domain;

public class PurchaseAmount {

    private static final int LOTTO_PRICE = 1000;

    private static final String NOT_NUMBER_ERROR = "[ERROR] 구입 금액은 숫자여야 합니다.";
    private static final String NOT_POSITIVE_ERROR = "[ERROR] 구입 금액은 0보다 커야 합니다.";
    private static final String NOT_DIVISIBLE_ERROR = "[ERROR] 구입 금액은 1,000원 단위여야 합니다.";

    private final int amount;

    public PurchaseAmount(String input) {
        int validatedAmount = validateAndParse(input);
        validateDivisible(validatedAmount);
        this.amount = validatedAmount;
    }

    private int validateAndParse(String input) {
        int parsedAmount;
        try {
            parsedAmount = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NOT_NUMBER_ERROR);
        }
        validatePositive(parsedAmount);
        return parsedAmount;
    }

    private void validatePositive(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(NOT_POSITIVE_ERROR);
        }
    }

    private void validateDivisible(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(NOT_DIVISIBLE_ERROR);
        }
    }

    public int getLottoCount() {
        return amount / LOTTO_PRICE;
    }

    public int getAmount() {
        return amount;
    }
}
