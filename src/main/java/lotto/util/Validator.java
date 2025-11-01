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
            throw new IllegalArgumentException(
                    ErrorMessages.IS_EMPTY_OR_NULL.getErrorMessage()
            );
        }
    }

    private static void validateOnlyDigits(String input) {
        if (!NUMERIC_PATTERN.matcher(input).matches()) {
            throw new IllegalArgumentException(
                    ErrorMessages.IS_NOT_DIGITS.getErrorMessage()
            );
        }
    }

    private static void validateOverMinimumNotOverMaximum(Long money) {
        if (money < MINIMUM_PRICE || money > MAXIMUM_PRICE) {
            throw new IllegalArgumentException(
                    ErrorMessages.IS_NOT_IN_BOUNDARY.getFormattedErrorMessage(MINIMUM_PRICE, MAXIMUM_PRICE)
            );
        }
    }

    private static void validateDividedByThousand(Long money) {
        if ((money % LOTTO_PRICE) != 0) {
            throw new IllegalArgumentException(
                    ErrorMessages.IS_NOT_DIVIDED_BY_THOUSAND.getFormattedErrorMessage(LOTTO_PRICE)
            );
        }
    }

    private static void validateEndWithDelimiter(String input) {
        if (input.endsWith(WINNING_DELIMITER)) {
            throw new IllegalArgumentException(
                    ErrorMessages.IS_END_WITH_DELIMITER.getErrorMessage()
            );
        }
    }
}
