package lotto.validator;

import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Pattern;

public class UserInputValidator {
    private static final String ERROR_PREFIX = "[ERROR] ";
    private static final int STRAT_NUMBER = 1;
    private static final int END_NUMBER = 45;

    public static void validatePurchaseMoney(int purchaseMoney) {
        if (purchaseMoney % 1000 != 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + "로또를 구매할 금액은 1,000으로 나누어 떨어져야 합니다.");
        }
    }

    public static void validateWinningUserInput(String userInput) {
        String regex = "^(\\d+,){5}\\d+$";

        validateWithRegex(userInput, regex);

        String[] splitWinningNumbers = userInput.split(",");
        validateNumberBetween(splitWinningNumbers);
        validateDuplication(splitWinningNumbers);
    }

    private static void validateDuplication(String[] splitWinningNumbers) {
        if (Arrays.asList(splitWinningNumbers).size() != new HashSet<>(Arrays.asList(splitWinningNumbers)).size()) {
            throw new IllegalArgumentException(ERROR_PREFIX + " 당첨 번호는 중복되지 않아야 합니다.");
        }
    }

    private static void validateNumberBetween(String[] splitWinningNumbers) {
        for (String winningNumber : splitWinningNumbers) {
            if (Integer.parseInt(winningNumber) < STRAT_NUMBER || Integer.parseInt(winningNumber) > END_NUMBER) {
                throw new IllegalArgumentException(ERROR_PREFIX
                        + "로또 번호는 "
                        + STRAT_NUMBER
                        + "부터 "
                        + END_NUMBER
                        + " 사이의 숫자여야 합니다.");
            }
        }
    }

    private static void validateWithRegex(String winningString, String regex) {
        if (!Pattern.matches(regex, winningString)) {
            throw new IllegalArgumentException(ERROR_PREFIX + "당첨 번호는 숫자 6개가 ','로 구분되어야 합니다.");
        }
    }

    public static void validateBonusWinningNumber(int bonusWinningNumber) {
        if (bonusWinningNumber < STRAT_NUMBER || bonusWinningNumber > END_NUMBER) {
            throw new IllegalArgumentException(ERROR_PREFIX
                    + "보너스 숫자는 "
                    + STRAT_NUMBER
                    + "부터 "
                    + END_NUMBER
                    + " 사이의 숫자여야 합니다.");
        }
    }
}
