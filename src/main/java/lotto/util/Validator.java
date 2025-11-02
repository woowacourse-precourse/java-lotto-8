package lotto.util;

import java.util.Objects;

public class Validator {
    private static final int NAME_MAX_LEN = 5;
    private static final String MSG_VALIDATE_EMPTY = "값이 비어있습니다.";
    private static final String MSG_VALIDATE_DIVISION_BY_ZERO = "0으로 나눌 수 없습니다.";
    private static final String MSG_VALIDATE_REMAIN = "으로 나누어 떨어지지 않습니다.";
    private static final String MSG_VALIDATE_DIGIT = "숫자만 입력 가능합니다.";
    private static final String MSG_VALIDATE_NUMBER_RANGE = "%d 부터 %d 사이의 숫자여야 합니다.";

    private Validator() {}

    public static void validateStringEmpty(String value) {
        if (Objects.isNull(value) || value.isBlank()) {
            throw new IllegalArgumentException(MSG_VALIDATE_EMPTY);
        }
    }

    public static void validateStringDigit(String value) {
        if (!value.chars().allMatch(Character::isDigit))
            throw new IllegalArgumentException(MSG_VALIDATE_DIGIT);
    }

    public static void validateNumberRemain(int dividend, int divisor) {
        if (divisor == 0) {
            throw new IllegalArgumentException(MSG_VALIDATE_DIVISION_BY_ZERO);
        }
        if (dividend / divisor > 0) {
            throw new IllegalArgumentException(divisor + MSG_VALIDATE_REMAIN);
        }
    }

    public static void validateNumberRange(int number, int min, int max) {
        if (number < min || number > max) {
            String errorMsg = String.format(MSG_VALIDATE_NUMBER_RANGE, min, max);
            throw new IllegalArgumentException(errorMsg);
        }
    }
}
