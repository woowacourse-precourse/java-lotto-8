package lotto.util;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ValidationUtils {

    private static final String  MONEY_LESS_ERROR = "[ERROR] 구입금액은 1,000원 이상이어야합니다.";
    private static final String  MONEY_UNIT_ERROR = "[ERROR] 구입금액은 1,000원 단위여야합니다.";
    private static final String  LOTTO_COUNT_ERROR = "[ERROR] 당첨 번호는 6개여야 합니다.";
    private static final String  LOTTO_DUPLICATE_ERROR = "[ERROR] 당첨 번호는 중복 될 수 없습니다.";
    private static final String  LOTTO_RANGE_ERROR = "[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.";
    private static final String  BONUS_DUPLICATE_ERROR = "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.";
    private static final int UNIT = 1000;
    private static final int MIN = 1;
    private static final int MAX = 45;
    private static final int SIZE = 6;

    public static void validateMoney(int money) {
        if (money < UNIT) {
            throw new IllegalArgumentException(MONEY_LESS_ERROR);
        }
        if (money % UNIT != 0) {
            throw new IllegalArgumentException(MONEY_UNIT_ERROR);
        }
    }

    public static void validateWinningNumbers(List<Integer> numbers) {
        if (numbers == null || numbers.size() != SIZE) {
            throw new IllegalArgumentException(LOTTO_COUNT_ERROR);
        }
        Set<Integer> numberSet = new HashSet<>();
        for (Integer n : numbers) {
            validateNumberRange(n);
            if (!numberSet.add(n)) {
                throw new IllegalArgumentException(LOTTO_DUPLICATE_ERROR);
            }
        }
    }

    public static void validateNumberRange(int number) {
        if (number < MIN || number > MAX) {
            throw new IllegalArgumentException(LOTTO_RANGE_ERROR);
        }
    }

    public static void validateBonusDuplicate(List<Integer> numbers, int bonus) {
        if (numbers.contains(bonus)) {
            throw new IllegalArgumentException(BONUS_DUPLICATE_ERROR);
        }
    }

}
