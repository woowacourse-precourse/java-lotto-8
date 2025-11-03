package lotto.util;

import java.util.List;

public class InputValidator {

    public static final int LOTTO_MIN_NUMBER = 1;
    public static final int LOTTO_MAX_NUMBER = 45;
    public static final int LOTTO_NUMBER_COUNT = 6;

    public static String checkBlank(String raw, String message) {
        if (raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException("[ERROR] " + message);
        }
        return raw.trim();
    }

    public static int parseToInt(String input, String message) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] " + message);
        }
    }

    public static void validateRange(int number, String message) {
        if (number < LOTTO_MIN_NUMBER || number > LOTTO_MAX_NUMBER) {
            throw new IllegalArgumentException("[ERROR] " + message);
        }
    }

    public static void validateDuplicate(List<Integer> numbers, String message) {
        long uniqueCount = numbers.stream().distinct().count();
        if (uniqueCount != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] " + message);
        }
    }

    public static void validateCount(List<Integer> numbers, String message) {
        if (numbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException("[ERROR] " + message);
        }
    }

    public static void validateBonusDuplicate(int bonus, List<Integer> winningNumbers, String message) {
        if (winningNumbers.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] " + message);
        }
    }
}
