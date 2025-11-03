package lotto;

import java.util.ArrayList;
import java.util.List;

public class NumberParser {
    public static int parseNumber(String rawNumber) {
        validateNumeric(rawNumber);
        int purchaseAmount = Integer.parseInt(rawNumber);
        return purchaseAmount;
    }

    public static void validateNumeric(String rawNum) {
        try {
            Integer.parseInt(rawNum);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자가 아닌 입력입니다.");
        }
    }

    public static List<Integer> parseNumbers(String rawWinningNumbers) {
        String[] tokens = rawWinningNumbers.split(",");
        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            int winningNumber = parseNumber(token);
            numbers.add(winningNumber);
        }
        return numbers;
    }
}
