package lotto;

import java.util.Arrays;
import java.util.List;

public class Parser {
    public int parseAmount(String amountInput) {
        return parseStringToInt(amountInput, "[ERROR] 구입 금액은 숫자여야 합니다.");
    }

    public int parseBonusNumber(String input) {
        return parseStringToInt(input, "[ERROR] 보너스 번호는 숫자여야 합니다.");
    }

    private int parseStringToInt(String input, String errorMessage) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    public List<Integer> parseMainNumbers(String input) {
        try {
            return Arrays.stream(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.");
        }
    }
}
