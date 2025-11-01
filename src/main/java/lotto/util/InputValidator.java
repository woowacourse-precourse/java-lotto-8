package lotto.util;

public class InputValidator {

    public static void validateNumeric(String input) {
        checkNull(input);
        checkBlank(input);
        checkNumberFormat(input);
    }

    public static void validateCommaSeparatedNumbers(String input) {
        checkNull(input);
        checkBlank(input);

        String[] numbers = input.split(",");
        for (String number : numbers) {
            checkNumberFormat(number.trim());
        }
    }

    private static void checkNull(String input) {
        if (input == null) {
            throw new IllegalArgumentException(ExceptionMessages.NULL_INPUT.get());
        }
    }

    private static void checkBlank(String input) {
        if (input.isBlank()) {
            throw new IllegalArgumentException(ExceptionMessages.BLANK_INPUT.get());
        }
    }

    private static void checkNumberFormat(String input) {
        try {
            Long.parseLong(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ExceptionMessages.NON_NUMERIC_INPUT.get());
        }
    }
}
