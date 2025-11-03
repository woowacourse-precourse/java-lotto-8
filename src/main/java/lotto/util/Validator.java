package lotto.util;

import java.util.HashSet;
import java.util.Set;

public class Validator {
    private static final String ERROR_PREFIX = "[ERROR] ";

    // 구입 금액 검증
    public static void validatePurchaseAmount(String input) {
        int amount;

        try {
            amount = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_PREFIX + "구입 금액은 숫자여야 합니다.");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + "구입 금액은 0원보다 커야 합니다.");
        }

        if (amount % 1000 != 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + "구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    // 당첨 번호 검증
    public static void validateWinningNumbers(String input) {
        String[] numbers = input.split(",");
        if (numbers.length != 6) {
            throw new IllegalArgumentException(ERROR_PREFIX + "당첨 번호는 6개여야 합니다.");
        }

        // 중복 번호 check
        Set<Integer> uniqueNumbers = new HashSet<>();
        for (String number : numbers) {
            int num = Integer.parseInt(number.trim());
            validateLottoNumber(number.trim());
            if (!uniqueNumbers.add(num)) {
                throw new IllegalArgumentException(ERROR_PREFIX + "당첨 번호는 중복될 수 없습니다.");
            }
        }
    }

    // 보너스 번호 검증
    public static void validateBonusNumber(String input) {
        validateLottoNumber(input);
    }

    // 로또 번호 개별 검증
    public static void validateLottoNumber(String number) {
        int num;
        try {
            num = Integer.parseInt(number);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_PREFIX + "로또 번호는 숫자여야 합니다.");
        }

        if (num < 1 || num > 45) {
            throw new IllegalArgumentException(ERROR_PREFIX + "로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }
}