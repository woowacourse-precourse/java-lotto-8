package lotto.util;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Validator {
    private static final String ERROR_PREFIX = "[ERROR] ";
    private static final int LOTTO_PRICE = 1000;
    private static final int LOTTO_SIZE = 6;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    private Validator() {}

    public static void validatePurchaseAmount(int amount) {
        if (amount <= 0 || amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + "구입 금액은 1000원 단위여야 합니다.");
        }
    }

    public static void validatePositive(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + "값은 0보다 커야 합니다.");
        }
    }

    public static void validateLottoNumbers(List<Integer> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException(ERROR_PREFIX + " 당첨 번호는 6개여야 합니다.");
        }

        Set<Integer> unique = new HashSet<>(numbers);
        if (unique.size() != numbers.size()) {
            throw new IllegalArgumentException(ERROR_PREFIX + " 중복된 번호가 있습니다.");
        }

        for (int number : numbers) {
            if (number < MIN_NUMBER || number > MAX_NUMBER) {
                throw new IllegalArgumentException(ERROR_PREFIX + " 번호는 1~45 사이여야 합니다.");
            }
        }
    }

    public static void validateBonusNumber(List<Integer> numbers, int bonusNumber) {
        Set<Integer> unique = new HashSet<>(numbers);
        if (unique.contains(bonusNumber)) {
            throw new IllegalArgumentException(ERROR_PREFIX + " 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }

        if (bonusNumber < MIN_NUMBER || bonusNumber > MAX_NUMBER) {
            throw new IllegalArgumentException(ERROR_PREFIX + " 보너스 번호는 1~45 사이여야 합니다.");
        }
    }

}
