package lotto.validate.Input;

import java.util.regex.Pattern;

import static lotto.validate.Input.InputErrorMessage.*;

public class InputValidator {

    private static final Pattern MATCH_INPUT_FORMAT = Pattern.compile("^[0-9, ]*$");
    private static final Pattern INPUT_NUMBER_FORMAT = Pattern.compile("^[0-9]*$");

    public void matchNumberValidate(String input) {
        validateBlank(input);
        validateMatchInputFormat(input);
    }

    public void numberValidate(String input){
        validateBlank(input);
        validateInputFormat(input);
    }

    private void validateBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(BLANK_INPUT.getMessage());
        }
    }

    private void validateMatchInputFormat(String input) {
        if (!MATCH_INPUT_FORMAT.matcher(input).matches()) {
            throw new IllegalArgumentException(INVALID_MATCH_NUMBER_FORMAT.getMessage());
        }
    }

    private void validateInputFormat(String input) {
        if (!INPUT_NUMBER_FORMAT.matcher(input).matches()) {
            throw new IllegalArgumentException(INVALID_NUMBER_INPUT_FORMAT.getMessage());
        }
    }
}
