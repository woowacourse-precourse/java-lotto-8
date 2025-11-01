package lotto.validator;

import static lotto.constant.Message.Error.InputValidator.EMPTY_INPUT;

import lotto.util.StringUtil;

public final class InputValidator {

    private InputValidator() {
    }

    public static void validateNotEmpty(String input) {
        if (!StringUtil.hasText(input)) {
            throw new IllegalArgumentException(EMPTY_INPUT);
        }
    }
}
