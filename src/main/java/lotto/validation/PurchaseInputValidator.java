package lotto.validation;

import lotto.exception.InputError;
import lotto.exception.InvalidInputException;

public class PurchaseInputValidator extends AbstractInputValidator {
    private static final int UNIT = 1_000;

    public PurchaseInputValidator() {
    }

    public void validate(String input) {
        validateNotNull(input, InputError.PURCHASE_NULL);
        validateNotBlank(input, InputError.PURCHASE_BLANK);
        validateDigitsOnly(input, InputError.PURCHASE_NON_DIGIT);
        validateMinimumAmount(input);
        validateAmountByUnit(input);
    }


    private void validateMinimumAmount(String input) {
        if (Integer.parseInt(input) < UNIT) {
            throw new InvalidInputException(InputError.PURCHASE_MINIMUM.getMessage());
        }
    }

    private void validateAmountByUnit(String input) {
        if (Integer.parseInt(input) % UNIT != 0) {
            throw new InvalidInputException(InputError.PURCHASE_UNIT.getMessage());
        }
    }
}
