package lotto.input;

import static lotto.constant.ErrorMessage.INPUT_BLANK;

import lotto.util.StringUtils;

public final class InputValidator {

    private InputValidator() {}

    public static void validateNotBlank(String input) {
        if (StringUtils.isBlank(input)) {
            throw new IllegalArgumentException(INPUT_BLANK.getMessage());
        }
    }
}
