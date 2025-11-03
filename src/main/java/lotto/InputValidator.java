package lotto;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class InputValidator {
    private static final int LOTTO_PRICE = 1000;
    private static final int MIN_LOTTO_NUMBER = 1;
    private static final int MAX_LOTTO_NUMBER = 45;
    private static final int LOTTO_NUMBER_COUNT = 6;

    public static int validatePurchaseAmount(String input) {
        int amount = parseToInt(input, "Purchase amount must be a number.");
        validatePositive(amount);
        validateDivisible(amount);
        return amount;
    }

    private static void validatePositive(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("[ERROR] Purchase amount must be positive.");
        }
    }

    private static void validateDivisible(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] Purchase amount must be divisible by 1000.");
        }
    }

    public static List<Integer> validateWinningNumbers(String input) {
        String[] tokens = input.split(",");
        validateNumberCount(tokens);

        List<Integer> numbers = parseToIntegers(tokens);
        validateRange(numbers);
        validateDuplicate(numbers);

        return numbers;
    }

    private static void validateNumberCount(String[] tokens) {
        if (tokens.length != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException("[ERROR] Winning numbers must be 6.");
        }
    }

    private static List<Integer> parseToIntegers(String[] tokens) {
        try {
            return java.util.Arrays.stream(tokens)
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] Winning numbers must be numbers.");
        }
    }

    private static void validateRange(List<Integer> numbers) {
        for (int number : numbers) {
            if (number < MIN_LOTTO_NUMBER || number > MAX_LOTTO_NUMBER) {
                throw new IllegalArgumentException("[ERROR] Winning numbers must be between 1 and 45.");
            }
        }
    }

    private static void validateDuplicate(List<Integer> numbers) {
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] Winning numbers cannot be duplicated.");
        }
    }

    public static int validateBonusNumber(String input, List<Integer> winningNumbers) {
        int bonusNumber = parseToInt(input, "Bonus number must be a number.");
        validateBonusRange(bonusNumber);
        validateBonusNotInWinning(bonusNumber, winningNumbers);
        return bonusNumber;
    }

    private static void validateBonusRange(int bonusNumber) {
        if (bonusNumber < MIN_LOTTO_NUMBER || bonusNumber > MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException("[ERROR] Bonus number must be between 1 and 45.");
        }
    }

    private static void validateBonusNotInWinning(int bonusNumber, List<Integer> winningNumbers) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] Bonus number cannot be same as winning numbers.");
        }
    }

    private static int parseToInt(String input, String errorMessage) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] " + errorMessage);
        }
    }
}