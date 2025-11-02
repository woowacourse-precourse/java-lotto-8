package lotto.validation;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.exception.LottoError;

public class LottoNumbersInputValidator {
    private static final String NUMBER_DELIMITER = ",";
    private static final int LOTTO_NUMBER_MIN = 1;
    private static final int LOTTO_NUMBER_MAX = 45;
    private static final int LOTTO_NUMBER_SIZE = 6;

    private LottoNumbersInputValidator() {
    }

    public static void validate(String numbersInput) {
        validateNotNull(numbersInput);
        validateNotBlank(numbersInput);
        List<String> tokens = toTokensFromInput(numbersInput);
        validateSizeIsSix(tokens);
        validateAllDigits(tokens);
        List<Integer> numbers = toNumbersFromTokens(tokens);
        validateRange(numbers);
        validateNoDuplicate(numbers);
    }

    private static void validateNotNull(String numbersInput) {
        if (numbersInput == null) {
            throw new IllegalArgumentException("[ERROR]");
        }
    }

    private static void validateNotBlank(String numbersInput) {
        if (numbersInput.isBlank()) {
            throw new IllegalArgumentException("[ERROR]");
        }
    }

    private static List<String> toTokensFromInput(String numbersInput) {
        return List.of(numbersInput.split(NUMBER_DELIMITER));
    }

    private static void validateSizeIsSix(List<String> tokens) {
        if (tokens.size() != LOTTO_NUMBER_SIZE) {
            throw new IllegalArgumentException("[ERROR]");
        }
    }

    private static void validateAllDigits(List<String> tokens) {
        if (tokens.stream()
                .anyMatch(token -> token.chars()
                        .anyMatch(ch -> !Character.isDigit(ch)))) {
            throw new IllegalArgumentException("");
        }
    }

    private static List<Integer> toNumbersFromTokens(List<String> tokens) {
        return tokens.stream()
                .map(Integer::parseInt)
                .toList();
    }

    private static void validateRange(List<Integer> numbers) {
        if (numbers.stream()
                .anyMatch(n -> n < LOTTO_NUMBER_MIN || n > LOTTO_NUMBER_MAX)) {
            throw new IllegalArgumentException("");
        }
    }

    private static void validateNoDuplicate(List<Integer> numbers) {
        java.util.Set<Integer> seen = new java.util.HashSet<>();
        for (Integer number : numbers) {
            if (!seen.add(number)) {
                throw new IllegalArgumentException("");
            }
        }
    }
}
