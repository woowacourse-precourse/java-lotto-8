package lotto.parser;

public class BonusNumberParser {
    public static int parse(String input) {
        validate(input);
        return Integer.parseInt(input);
    }

    private static void validate(String input) {
        validateNotEmpty(input);
        validateNumeric(input);
    }

    private static void validateNotEmpty(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 입력값은 비어있지 않아야 합니다.");
        }
    }

    private static void validateNumeric(String input) {
        if (!isDigits(input)) {
            throw new IllegalArgumentException("[ERROR] 입력값은 정수여야 합니다.");
        }
    }

    private static boolean isDigits(String input) {
        return input.chars().allMatch(Character::isDigit);
    }
}
