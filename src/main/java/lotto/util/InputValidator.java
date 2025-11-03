package lotto.util;

import java.util.Arrays;
import java.util.Objects;
import lotto.constant.ErrorMessage;

public class InputValidator {
    private InputValidator() {
    }

    public static void validateIndividualElements(String[] elements) {
        boolean hasInvalidElement = Arrays.stream(elements).anyMatch(
            e -> Objects.isNull(e) || e.isBlank()
        );
        if (hasInvalidElement) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_CANNOT_BE_BLANK);
        }
    }
}
