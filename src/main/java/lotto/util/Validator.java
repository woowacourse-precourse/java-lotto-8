package lotto.util;

import static lotto.util.Constants.*;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public final class Validator {

    private Validator() {
    }


    /**
     * (TDD) 구입 금액 유효성 검사 (숫자, 1000원 단위, 0원 이상)
     */
    public static int validatePurchaseAmount(String input) {
        int amount = validateIsNumeric(input, "구입 금액");
        validateIsDivisibleByPrice(amount);
        validateIsPositive(amount);
        return amount;
    }

    // 컨트롤러가 사용할 수 있도록 int로 반환
    private static int validateIsNumeric(String input, String type) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_PREFIX + type + "은(는) 숫자여야 합니다.");
        }
    }

    // 1000원 단위 확인
    private static void validateIsDivisibleByPrice(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + "구입 금액은 " + LOTTO_PRICE + "원 단위여야 합니다.");
        }
    }

    // 구입 금액 확인 (0원 이상)
    private static void validateIsPositive(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + "구입 금액은 0보다 커야 합니다.");
        }
    }

    /**
     * (TDD) 당첨 번호 유효성 검사 (개수, 숫자, 범위, 중복)
     * 성공 시 Controller가 사용할 List<Integer> 반환
     */
    public static List<Integer> validateWinningNumbers(String input) {
        List<String> stringNumbers = splitByDelimiter(input);
        validateNumberCount(stringNumbers);

        List<Integer> numbers = convertToIntegerList(stringNumbers);
        validateNumbersRange(numbers); // (범위 검사)
        validateNoDuplicates(numbers); // (중복 검사)

        return numbers;
    }

    // 공백 검사
    private static List<String> splitByDelimiter(String input) {
        return Arrays.asList(input.split(Constants.DELIMITER, -1));
    }

    // 당첨 번호 개수 검사
    private static void validateNumberCount(List<String> numbers) {
        if (numbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(ERROR_PREFIX + "당첨 번호는 " + LOTTO_NUMBER_COUNT + "개여야 합니다.");
        }
    }

    // 자료형 검사
    private static List<Integer> convertToIntegerList(List<String> stringNumbers) {
        try {
            return stringNumbers.stream()
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_PREFIX + "당첨 번호는 숫자여야 합니다.");
        }
    }

    // 당첨 번호 목록 전체에 대한 범위 검사
    private static void validateNumbersRange(List<Integer> numbers) {
        for (int number : numbers) {
            validateNumberRange(number);
        }
    }

    // 단일 숫자에 대한 범위 검사
    private static void validateNumberRange(int number) {
        if (number < MIN_LOTTO_NUMBER || number > MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException(
                    ERROR_PREFIX + "로또 번호는 " + MIN_LOTTO_NUMBER + "부터 " + MAX_LOTTO_NUMBER + " 사이의 숫자여야 합니다.");
        }
    }

    // 중복 검사
    private static void validateNoDuplicates(List<Integer> numbers) {
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(ERROR_PREFIX + "당첨 번호는 중복될 수 없습니다.");
        }
    }

    /**
     * (TDD) 보너스 번호 유효성 검사 (숫자, 범위, 당첨 번호와 중복)
     */
    public static int validateBonusNumber(String input, List<Integer> winningNumbers) {
        int bonusNumber = validateIsNumeric(input, "보너스 번호");
        validateNumberRange(bonusNumber);
        validateBonusDuplicate(bonusNumber, winningNumbers);
        return bonusNumber;
    }

    // 중복 검사
    private static void validateBonusDuplicate(int bonusNumber, List<Integer> winningNumbers) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(ERROR_PREFIX + "보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}
