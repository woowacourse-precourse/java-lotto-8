package lotto.view;

import lotto.view.exception.InputErrorMessages;

public final class InputValidator {
    private InputValidator() {
    }

    public static void validateBlankValue(final String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(InputErrorMessages.BLANK_VALUE.getMessage());
        }
    }
}
