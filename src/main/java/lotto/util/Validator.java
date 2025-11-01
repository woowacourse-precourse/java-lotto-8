package lotto.util;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public final class Validator {

    private static final long LOTTO_PRICE = 1000L;
    private static final long MINIMUM_PRICE = 1L;
    private static final long MAXIMUM_PRICE = 100000L;
    private static final String WINNING_DELIMITER = ",";
    private static final Pattern NUMERIC_PATTERN = Pattern.compile("^\\d+$");

    private Validator() {
    }

    public static void validatePurchaseMoney(String input) {
        validateEmptyOrNull(input);
        validateOnlyDigits(input);

        long money = Long.parseLong(input);
        validateOverMinimumNotOverMaximum(money);
        validateDividedByThousand(money);
    }

    public static void validateWinning(String input) {
        validateEmptyOrNull(input);
        validateEndWithDelimiter(input);

        List<String> numbers = Arrays.stream(input.split(WINNING_DELIMITER))
                .map(String::trim)
                .toList();

        numbers.forEach(Validator::validateOnlyDigits);
    }

    public static void validateBonus(String input) {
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

    private static void validateOverMinimumNotOverMaximum(Long money) {
        if (money > MAXIMUM_PRICE || money < MINIMUM_PRICE) {
            throw new IllegalArgumentException(
                    "[ERROR] 구입 금액은 " + MINIMUM_PRICE + "원 이상 " + MAXIMUM_PRICE + "원 이하여야 합니다.");
        }
    }

    private static void validateDividedByThousand(Long money) {
        if ((money % LOTTO_PRICE) != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 " + LOTTO_PRICE + "원 단위여야 합니다.");
        }
    }

    private static void validateEndWithDelimiter(String input) {
        if (input.endsWith(WINNING_DELIMITER)) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호 형식이 올바르지 않습니다.");
        }
    }
}
