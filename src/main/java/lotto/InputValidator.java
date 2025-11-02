package lotto;

import java.util.Arrays;
import java.util.List;

public class InputValidator {
    private static final int LOTTO_PRICE = 1000;
    private static final String DELIMITER = ",";

    public int validatePurchaseAmount(String input) {
        int amount = validateNumber(input);
        validateDivisibleByPrice(amount);
        return amount;
    }

    private int validateNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해주세요.");
        }
    }

    private void validateDivisibleByPrice(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위로 입력해야 합니다.");
        }
    }

    public List<Integer> validateWinningNumbers(String input) {
        List<Integer> numbers = parseNumbers(input);
        return numbers;
    }

    public int validateBonusNumber(String input) {
        return validateNumber(input);
    }

    private List<Integer> parseNumbers(String input) {
        return Arrays.stream(input.split(DELIMITER))
                .map(String::trim)
                .map(this::validateNumber)
                .toList();
    }
}