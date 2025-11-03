package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LottoValidator {

    private static final int LOTTO_SIZE = 6;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private static final int UNIT = 1000;

    private static final String ERROR_EMPTY_INPUT = "[ERROR] 입력값이 비어 있습니다.";
    private static final String ERROR_NOT_INTEGER = "[ERROR] 숫자만 입력할 수 있습니다.";
    private static final String ERROR_INVALID_AMOUNT = "[ERROR] 구입 금액은 1000원 단위의 양수여야 합니다.";
    private static final String ERROR_INVALID_SIZE = "[ERROR] 로또 번호는 6개여야 합니다.";
    private static final String ERROR_INVALID_RANGE = "[ERROR] 로또 번호는 1부터 45 사이여야 합니다.";
    private static final String ERROR_DUPLICATE = "[ERROR] 로또 번호에 중복이 있습니다.";
    private static final String ERROR_DUPLICATE_BONUS = "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.";

    private LottoValidator() {
    }

    // --- 공통 유효성 ---
    public static void validateNotEmpty(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(ERROR_EMPTY_INPUT);
        }
    }

    public static int validateInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_NOT_INTEGER);
        }
    }

    // --- 금액 검증 ---
    public static void validatePurchaseAmount(int amount) {
        if (amount <= 0 || amount % UNIT != 0) {
            throw new IllegalArgumentException(ERROR_INVALID_AMOUNT);
        }
    }

    // --- 로또 번호 검증 ---
    public static void validateLottoNumbers(List<Integer> numbers) {
        validateSize(numbers);
        validateRange(numbers);
        validateDuplicate(numbers);
    }

    private static void validateSize(List<Integer> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException(ERROR_INVALID_SIZE);
        }
    }

    private static void validateRange(List<Integer> numbers) {
        boolean outOfRange = numbers.stream()
                .anyMatch(n -> n < MIN_NUMBER || n > MAX_NUMBER);
        if (outOfRange) {
            throw new IllegalArgumentException(ERROR_INVALID_RANGE);
        }
    }

    private static void validateDuplicate(List<Integer> numbers) {
        Set<Integer> unique = new HashSet<>(numbers);
        if (unique.size() != numbers.size()) {
            throw new IllegalArgumentException(ERROR_DUPLICATE);
        }
    }

    // --- 보너스 번호 검증 ---
    public static void validateBonusNumber(int bonus, List<Integer> winningNumbers) {
        if (bonus < MIN_NUMBER || bonus > MAX_NUMBER) {
            throw new IllegalArgumentException(ERROR_INVALID_RANGE);
        }
        if (winningNumbers.contains(bonus)) {
            throw new IllegalArgumentException(ERROR_DUPLICATE_BONUS);
        }
    }
}
