package lotto.validator;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static lotto.enums.ErrorMessages.*;

public class WinningNumberValidator {
    public static void validateDuplicate(List<Integer> winningNums) {
        Set<Integer> numbers = new HashSet<>(winningNums);
        if (numbers.size() != winningNums.size()) {
            throw new IllegalArgumentException(WINNING_NUMBER_NOT_DUPLICATE.getMessage());
        }
    }

    public static void validateBlank(String[] rawWinningNums) {
        boolean hasBlank = Arrays.stream(rawWinningNums)
                .anyMatch(String::isBlank);
        if (hasBlank) {
            throw new IllegalArgumentException(WINNING_NUMBER_NOT_BLANK.getMessage());
        }
    }

    public static List<Integer> validateNumber(String[] rawWinningNums) {
        try {
            return Arrays.stream(rawWinningNums)
                    .map(WinningNumberValidator::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(WINNING_NUMBER_NOT_INTEGER.getMessage());
        }
    }

    public static Integer parseInt(String lottoNumber) {
        try {
            return Integer.parseInt(lottoNumber.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(WINNING_NUMBER_NOT_INTEGER.getMessage());
        }
    }

    public static void validateRanges(List<Integer> winningNums) {
        boolean hasInvalidNumber = winningNums.stream()
                .anyMatch(WinningNumberValidator::isInvalidNumber);
        if (hasInvalidNumber) {
            throw new IllegalArgumentException(LOTTO_NUMBER_RANGE.getMessage());
        }
    }

    private static boolean isInvalidNumber(Integer num) {
        return num < 1 || num > 45;
    }
}
