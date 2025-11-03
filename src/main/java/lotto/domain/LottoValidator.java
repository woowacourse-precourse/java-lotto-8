package lotto.domain;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class LottoValidator {

    private static final String ERROR_PREFIX = "[ERROR] ";
    private static final String DELIMITER = ",";
    private static final int LOTTO_PRICE = 1000;
    private static final int LOTTO_NUMBER_COUNT = 6;
    private static final int MIN_LOTTO_NUMBER = 1;
    private static final int MAX_LOTTO_NUMBER = 45;

    private LottoValidator() {
    }

    // --- 1. 구입 금액 검증 ---
    public static int validatePurchaseAmount(String input) {
        int amount = parseNumeric(input, ERROR_PREFIX + "구입 금액은 숫자여야 합니다.");
        validateDivisibleByLottoPrice(amount);
        validatePositive(amount);
        return amount;
    }

    private static void validateDivisibleByLottoPrice(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + "구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    private static void validatePositive(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + "구입 금액은 0보다 커야 합니다.");
        }
    }

    // --- 2. 당첨 번호 검증 ---
    public static List<Integer> validateWinningNumbers(String input) {
        List<String> numberStrings = splitByDelimiter(input);
        validateCount(numberStrings);
        List<Integer> numbers = parseAllToNumeric(numberStrings);
        validateRange(numbers);
        validateNoDuplicates(numbers);
        return numbers;
    }

    private static List<String> splitByDelimiter(String input) {
        // 쉼표(,) 앞뒤의 공백을 허용하고 제거합니다.
        return Arrays.stream(input.split(DELIMITER))
                .map(String::trim)
                .collect(Collectors.toList());
    }

    private static void validateCount(List<String> numberStrings) {
        if (numberStrings.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(ERROR_PREFIX + "당첨 번호는 6개여야 합니다.");
        }
    }

    private static List<Integer> parseAllToNumeric(List<String> numberStrings) {
        try {
            return numberStrings.stream()
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_PREFIX + "당첨 번호는 숫자만 입력해야 합니다.");
        }
    }

    private static void validateRange(List<Integer> numbers) {
        if (numbers.stream().anyMatch(n -> n < MIN_LOTTO_NUMBER || n > MAX_LOTTO_NUMBER)) {
            throw new IllegalArgumentException(ERROR_PREFIX + "로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private static void validateNoDuplicates(List<Integer> numbers) {
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException(ERROR_PREFIX + "당첨 번호에 중복된 숫자가 있습니다.");
        }
    }

    // --- 3. 보너스 번호 검증 ---
    public static int validateBonusNumber(String input, List<Integer> winningNumbers) {
        int bonusNumber = parseNumeric(input, ERROR_PREFIX + "보너스 번호는 숫자여야 합니다.");
        validateBonusRange(bonusNumber);
        validateBonusDuplicate(bonusNumber, winningNumbers);
        return bonusNumber;
    }

    private static void validateBonusRange(int number) {
        if (number < MIN_LOTTO_NUMBER || number > MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException(ERROR_PREFIX + "보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private static void validateBonusDuplicate(int bonusNumber, List<Integer> winningNumbers) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(ERROR_PREFIX + "보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    // --- 공용 헬퍼 ---
    private static int parseNumeric(String input, String errorMessage) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
}