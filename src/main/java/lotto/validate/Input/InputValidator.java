package lotto.validate.Input;

import java.util.regex.Pattern;

import static lotto.validate.Input.InputErrorMessage.BLANK_INPUT;
import static lotto.validate.Input.InputErrorMessage.NOT_INPUT_FORMAT;

public class InputValidator {

    private static final Pattern inputFormat = Pattern.compile("^[0-9, ]*$");

    public void validate(String input) {
        validateBlank(input);
        validateInputFormat(input);
    }

    private void validateBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(BLANK_INPUT.getMessage());
        }
    }

    private void validateInputFormat(String input) {
        if (!inputFormat.matcher(input).matches()) {
            throw new IllegalArgumentException(NOT_INPUT_FORMAT.getMessage());
        }
    }
}
