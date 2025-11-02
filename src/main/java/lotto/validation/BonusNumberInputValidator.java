package lotto.validation;

import lotto.exception.InputError;
import lotto.exception.InvalidInputException;

public class BonusNumberInputValidator extends AbstractInputValidator {
    private static final int BONUS_NUMBER_MIN = 1;
    private static final int BONUS_NUMBER_MAX = 45;

    public BonusNumberInputValidator() {
    }

    public void validate(String input) {
        validateNotNull(input, InputError.BONUS_NULL);
        validateNotBlank(input, InputError.BONUS_BLANK);
        validateDigitsOnly(input, InputError.BONUS_NON_DIGIT);
        validateRange(input);
    }

    private void validateRange(String input) {
        int number = Integer.parseInt(input);
        if (number < BONUS_NUMBER_MIN || number > BONUS_NUMBER_MAX) {
            throw new InvalidInputException(InputError.BONUS_RANGE.getMessage());
        }
    }
}
