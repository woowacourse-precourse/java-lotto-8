package lotto.validation;

import java.util.List;

public class BonusNumberInputValidator {
    private static final int BONUS_NUMBER_MIN = 1;
    private static final int BONUS_NUMBER_MAX = 45;

    private BonusNumberInputValidator() {
    }

    public static void validate(String numbersInput) {
        validateNotNull(numbersInput);
        validateNotBlank(numbersInput);
        validateDigitsOnly(numbersInput);
        validateRange(numbersInput);
    }

    private static void validateNotNull(String numbersInput) {
        if (numbersInput == null) {
            throw new IllegalArgumentException("[ERROR]");
        }
    }

    private static void validateNotBlank(String numbersInput) {
        if (numbersInput.isBlank()) {
            throw new IllegalArgumentException("[ERROR]");
        }
    }

    private static void validateDigitsOnly(String numbersInput) {
        if (!numbersInput.chars().allMatch(Character::isDigit)) {
            throw new IllegalArgumentException("[ERROR]");
        }
    }

    private static void validateRange(String numbersInput) {
        int number = Integer.parseInt(numbersInput);
        if (number < BONUS_NUMBER_MIN || number > BONUS_NUMBER_MAX) {
            throw new IllegalArgumentException("[ERROR]");
        }
    }
}
