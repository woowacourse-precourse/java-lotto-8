package lotto.util;

public class StringNullValidator {
    public static void validateNull(String input, String errorMessage) {
        if (input == null) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
}
