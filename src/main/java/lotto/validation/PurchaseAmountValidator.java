package lotto.validation;

public class PurchaseAmountValidator extends AbstractValidator<String> {

    private static final int LOTTO_PRICE = 1_000;
    private static final int MAX_PURCHASE_AMOUNT = 10_000;

    @Override
    public void validate(String input) {
        validateNotEmpty(input);
        int amount = parseInt(input);
        // 구매 금액이 1,000 ~ 10,000원이 아닐 시 예외
        validateNumberInRange(amount, LOTTO_PRICE, MAX_PURCHASE_AMOUNT,
                ErrorMessage.ERROR_PURCHASE_AMOUNT_OUT_OF_RANGE.getMessage());

        // 구매 금액이 1,000 단위가 아닐 시 예외
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PURCHASE_AMOUNT_INVALID_UNIT.getMessage());
        }
    }

    public int getAmount(String input) {
        validate(input);

        return parseInt(input);
    }
}
