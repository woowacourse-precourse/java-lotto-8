package lotto.application;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputValidator {
    private static final int LOTTO_PRICE = 1_000;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    public static int parsePurchaseAmount(String input) {
        try {
            int amount = Integer.parseInt(input.trim());
            validatePurchaseAmount(amount);
            return amount;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해 주세요.");
        }
    }

    private static void validatePurchaseAmount(int amount) {
        if (amount < LOTTO_PRICE) {
            throw new IllegalArgumentException("[ERROR] 구매 금액은 1,000원 이상이어야 합니다.");
        }
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구매 금액은 1,000원 단위로 입력해 주세요.");
        }
    }

    public static List<Integer> parseWinningNumbers(String input) {
        String[] numbers = input.split(",");
        List<Integer> winningNumbers = Arrays.stream(numbers)
                .map(String::trim)
                .map(InputValidator::parseNumber)
                .collect(Collectors.toList());
        return winningNumbers;
    }

    public static int parseBonusNumber(String input) {
        return parseNumber(input.trim());
    }

    private static int parseNumber(String input) {
        try {
            int number = Integer.parseInt(input);
            validateNumberRange(number);
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해 주세요.");
        }
    }

    private static void validateNumberRange(int number) {
        if (number < MIN_NUMBER || number > MAX_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }
}

