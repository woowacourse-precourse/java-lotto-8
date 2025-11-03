package lotto;

import java.util.Arrays;
import java.util.List;

public final class InputParser {
    private static final String DELIMITER = ",";

    private InputParser() {}

    public static int parsePurchaseAmount(String purchaseAmountText) {
        try {
            return Integer.parseInt(purchaseAmountText);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구매 금액 입력 값은 숫자여야 합니다.");
        }
    }

    public static List<Integer> parseWinningNumber(String winningNumberText) {
        try {
            return Arrays.stream(winningNumberText.split(DELIMITER))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 ,로 구분된 숫자여야 합니다");
        }
    }

    public static int parseBonusNumber(String bonusNumberText) {
        try {
            return Integer.parseInt(bonusNumberText);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다");
        }
    }
}
