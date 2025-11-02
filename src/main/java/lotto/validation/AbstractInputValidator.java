package lotto.validation;

import lotto.exception.InputError;
import lotto.exception.InvalidInputException;

public abstract class AbstractInputValidator {

    protected void validateNotNull(String input, InputError error) {
        if (input == null) {
            throw new InvalidInputException(error.getMessage());
        }
    }

    protected void validateNotBlank(String input, InputError error) {
        if (input.isBlank()) {
            throw new InvalidInputException(error.getMessage());
        }
    }

    protected void validateDigitsOnly(String input, InputError error) {
        if (!input.chars().allMatch(Character::isDigit)) {
            throw new InvalidInputException(error.getMessage());
        }
    }
}