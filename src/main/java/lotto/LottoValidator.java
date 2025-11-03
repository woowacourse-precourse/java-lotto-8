package lotto;

import java.util.Arrays;
import java.util.List;

public class LottoValidator {
    private static final int LOTTO_PRICE = 1000;
    private static final String DELIMITER = ",";

    public static void validatePurchaseAmount(String input) {
        validateNumeric(input);
        int amount = Integer.parseInt(input);
        validatePositive(amount);
        validateDivisible(amount);
    }

    private static void validateNumeric(String input) {
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }

    private static void validatePositive(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 0보다 커야 합니다.");
        }
    }

    private static void validateDivisible(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    public static List<Integer> parseWinningNumbers(String input) {
        String[] tokens = input.split(DELIMITER);
        return Arrays.stream(tokens)
                .map(String::trim)
                .map(LottoValidator::parseNumber)
                .toList();
    }

    public static int parseBonusNumber(String input) {
        return parseNumber(input);
    }

    private static int parseNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자 형식이 올바르지 않습니다.");
        }
    }
}