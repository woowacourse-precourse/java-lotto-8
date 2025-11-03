package lotto.util;

public class Parser {
    private static final String ERROR_PREFIX = "[ERROR]";

    public static int parseInt(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(ERROR_PREFIX + " 숫자를 입력해야 합니다.");
        }

        String trimmed = input.trim();

        for (char ch : trimmed.toCharArray()) {
            if (!Character.isDigit(ch)) {
                throw new IllegalArgumentException(ERROR_PREFIX + " 숫자를 입력해야 합니다.");
            }
        }
        return Integer.parseInt(trimmed);
    }
}
