package lotto.presentation.util;

import lotto.application.message.ErrorMessage;

public class LottoInputValidator {

    private LottoInputValidator() {
        // 인스턴스화 방지 (유틸 클래스)
    }

    // 입력값이 비어있는지 검증
    public static void validateNotEmpty(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_INPUT.getMessage());
        }
    }

    // 입력 값이 숫자인지 검증
    public static void validateNumeric(String input) {
        if (!input.matches("^-?[0-9]+$")) {
            throw new IllegalArgumentException(ErrorMessage.NON_NUMERIC_INPUT.getMessage());
        }
    }

    // 입력 값이 int 범위를 초과하지 않았는지 검증
    public static void validateIntRange(String input) {
        try {
            Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.OUT_OF_INT_RANGE.getMessage());
        }
    }

    // 입력 값이 0이거나 음수가 아닌지 검증
    public static void validatePositive(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException(ErrorMessage.NON_POSITIVE_NUMBER.getMessage());
        }
    }
}
