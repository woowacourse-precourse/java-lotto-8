package lotto.input;

import static lotto.constant.ErrorMessage.INPUT_BLANK;
import static lotto.constant.ErrorMessage.UTILITY_CLASS_INSTANTIATION_ERROR;

import lotto.util.StringUtils;

public final class InputValidator {

    private InputValidator() {
        throw new AssertionError(UTILITY_CLASS_INSTANTIATION_ERROR.getMessage());
    }

    public static void validateNotBlank(String input) {
        if (StringUtils.isBlank(input)) {
            throw new IllegalArgumentException(INPUT_BLANK.getMessage());
        }
    }
}
