package lotto.validator;

import java.util.HashSet;
import java.util.List;

public class BusinessLogicValueValidator {

    private static final int LOTTO_NUMBER_COUNT = 6;
    private static final int LOTTO_MIN_NUMBER = 1;
    private static final int LOTTO_MAX_NUMBER = 45;
    private static final int PURCHASE_UNIT = 1000;

    private static final String ERROR_RANGE = "[ERROR] 범위를 벗어난 로또 번호 입니다.";
    private static final String ERROR_DUPLICATE = "[ERROR] 중복된 번호가 존재합니다.";
    private static final String ERROR_COUNT = "[ERROR] 로또 번호는 6개여야 합니다.";
    private static final String ERROR_PURCHASE = "[ERROR] 구입 금액은 1000원 단위의 양수여야 합니다.";

    public static void validate(List<Integer> numbers) {
        validateNumOfLotto(numbers);
        validateRangeof(numbers);
        validateRepetition(numbers);
    }

    public static void validateRangeof(List<Integer> numbers) {
        for (int number : numbers) {
            validateRangeOf(number);
        }
    }

    public static void validateRangeOf(int number) {
        if (number < LOTTO_MIN_NUMBER || number > LOTTO_MAX_NUMBER) {
            throw new IllegalArgumentException(ERROR_RANGE);
        }
    }

    public static void validateRepetition(List<Integer> numbers) {
        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new IllegalArgumentException(ERROR_DUPLICATE);
        }
    }

    public static void validateNumOfLotto(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(ERROR_COUNT);
        }
    }

    public static void validatePurchaseAmount(int purchaseAmount) {
        if (purchaseAmount % PURCHASE_UNIT != 0 || purchaseAmount <= 0) {
            throw new IllegalArgumentException(ERROR_PURCHASE);
        }
    }
}
