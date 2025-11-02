package lotto.util;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Validator {
    public class ErrorMessages {
        private ErrorMessages() {}
        public static final String NOT_A_NUMBER = "[ERROR] 잘못된 입력입니다. 숫자를 입력해 주세요.";
        public static final String NEGATIVE_NUMBER = "[ERROR] 구입 금액은 음수가 될 수 없습니다.";
        public static final String INVALID_WINNING_NUMBERS = "[ERROR] 당첨 번호는 1~45 사이의 중복되지 않은 6개 숫자여야 합니다.";
        public static final String INVALID_BONUS_NUMBER = "[ERROR] 보너스 번호는 1~45 사이의 숫자여야 합니다.";
        public static final String DUPLICATED_BONUS_NUMBER = "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.";
    }

    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private static final int LOTTO_SIZE = 6;

    public static int validatePurchaseAmount(String input) {
        try {
            int amount = Integer.parseInt(input);
            if (amount < 0) {
                throw new IllegalArgumentException(ErrorMessages.NEGATIVE_NUMBER);
            }
            return amount;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessages.NOT_A_NUMBER);
        }
    }

    public static List<Integer> validateWinningNumbers(String input) {
        try {
            List<Integer> numbers = Arrays.stream(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());

            if (numbers.size() != LOTTO_SIZE ||
                    numbers.stream().distinct().count() != LOTTO_SIZE ||
                    numbers.stream().anyMatch(num -> num < MIN_NUMBER || num > MAX_NUMBER)) {
                throw new IllegalArgumentException(ErrorMessages.INVALID_WINNING_NUMBERS);
            }
            return numbers;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessages.NOT_A_NUMBER);
        }
    }

    public static int validateBonusNumber(String input, List<Integer> winningNumbers) {
        try {
            int bonus = Integer.parseInt(input);

            if (bonus < MIN_NUMBER || bonus > MAX_NUMBER) {
                throw new IllegalArgumentException(ErrorMessages.INVALID_BONUS_NUMBER);
            }

            if (winningNumbers.contains(bonus)) {
                throw new IllegalArgumentException(ErrorMessages.DUPLICATED_BONUS_NUMBER);
            }

            return bonus;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessages.NOT_A_NUMBER);
        }
    }


}
