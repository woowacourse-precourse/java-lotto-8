package lotto.util;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class Validator {
    private Validator() {}

    public static void validateSize (int currentSize, int expectedSize, String errorMessage) {
        if (currentSize != expectedSize) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    public static void validateStringEmpty(String value, String errorMessage) {
        if (Objects.isNull(value) || value.isBlank()) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    public static void validateDuplicates(List<Integer> numbers, String errorMessage) {
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    public static void validateStringDigit(String value, String errorMessage) {
        if (!value.chars().allMatch(Character::isDigit))
            throw new IllegalArgumentException(errorMessage);
    }

    public static void validateDivisible(int dividend, int divisor, String errorMessage) {
        if (divisor == 0) {
            throw new IllegalArgumentException(ErrorMessage.DIVISION_BY_ZERO.getMessage());
        }
        if (dividend / divisor > 0) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    public static void validateNumberRange(int number, int min, int max, String errorMessage) {
        if (number < min || number > max) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
}
