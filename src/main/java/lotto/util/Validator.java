package lotto.util;

import java.util.regex.Pattern;

public final class Validator {

    private static final long LOTTO_PRICE = 1000L;
    private static final Pattern NUMERIC_PATTERN = Pattern.compile("^\\d+$");

    private Validator() {
    }

    public static void validatePurchaseMoney(String input) {
        validateIsNumeric(input);
        long money = Long.parseLong(input);
        validateDividedByThousand(money);
    }

    private static void validateIsNumeric(String input) {
        validateEmptyOrNull(input);
        validateOnlyDigits(input);
    }

    private static void validateEmptyOrNull(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 입력값이 비어있거나 공백입니다.");
        }
    }

    private static void validateOnlyDigits(String input) {
        if (!NUMERIC_PATTERN.matcher(input).matches()) {
            throw new IllegalArgumentException("[ERROR] 숫자가 아닌 다른 값이 입력되었습니다.");
        }
    }

    private static void validateDividedByThousand(Long money) {
        if ((money % LOTTO_PRICE) != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은" + LOTTO_PRICE + "원 단위여야 합니다.");
        }
    }
}
