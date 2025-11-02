package lotto.Utils;

import java.util.List;

public class InputValidator {
    public void validateInt(String input) {
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                ErrorMessages.INVALID_NUMBER_FORMAT
            );
        }
    }

    public void validatePositiveInt(String input) {
        validateInt(input);
        int number = Integer.parseInt(input);
        if (number <= 0) {
            throw new IllegalArgumentException(
                ErrorMessages.NEGATIVE_NUMBER_INPUT
            );
        }
    }

    public void validateMultipleInt(String input, String delimiter) {
        String[] parts = input.split(delimiter);
        for (String part : parts) {
            validateInt(part.trim());
        }
    }

    public void validateMultiplePositiveInt(String input, String delimiter) {
        String[] parts = input.split(delimiter);
        for (String part : parts) {
            validatePositiveInt(part.trim());
        }
    }
}
