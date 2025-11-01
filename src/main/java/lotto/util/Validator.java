package lotto.util;

public final class Validator {
    private Validator() {
    }

    public static void validatePurchaseMoney(String input) {
        validateEmptyOrNull(input);
    }

    private static void validateEmptyOrNull(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 입력값이 비어있거나 공백입니다.");
        }
    }
}
