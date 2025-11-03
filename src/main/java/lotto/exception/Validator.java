package lotto.exception;

import java.util.HashSet;
import java.util.Set;

public class Validator {
    // 로또 구입 금액 검증
    public void validatePurchasePrice(String input) {
        isNullOrEmpty(input, "[ERROR] 구입 금액을 입력해주세요."); // 1. 입력한 값이 null이거나 빈 문자열인지 확인
        isNumeric(input); // 2. 입력한 값이 숫자인지 확인
        isThousandUnitPositive(input); // 3. 입력한 값이 1000원 단위의 양수인지 확인
    }

    // 당첨 번호 검증
    public Integer[] validateWinningNumbers(String input) {
        isNullOrEmpty(input, "[ERROR] 당첨 번호를 입력해주세요."); // 1. 공백을 입력한 경우
        Integer[] numbers = isInvalidCharacterWinningNumbers(input); // 2. 숫자와 쉼표를 제외한 다른 문자가 포함된 경우
        isSixWinningNumbers(numbers); // 3. 당첨 번호의 개수가 6개가 아닌 경우
        checkDuplicateWinningNumbers(numbers); // 4. 당첨 번호에 중복된 값이 포함된 경우
        isOutOfRangeWinningNumbers(numbers); // 5. 당첨 번호에 1~45 범위 밖의 값이 포함된 경우

        return numbers;
    }

    // 보너스 번호 검증
    public void validateBonusNumber(String input, Integer[] winningNumbers) {
        isNullOrEmpty(input, "[ERROR] 보너스 번호를 입력해주세요."); // 1. 공백을 입력한 경우
        Integer bonusNumber = isNumericBonusNumber(input); // 2. 숫자가 아닌 값을 입력한 경우
        isBonusNumberInWinningNumbers(bonusNumber, winningNumbers); // 3. 보너스 번호가 당첨 번호에 포함된 경우
        isOutOfRangeBonusNumber(bonusNumber); // 4. 보너스 번호에 1~45 범위 밖의 값이 포함된 경우
    }

    // ================== 공통 메서드 [S] ==================
    // 입력 값이 null이거나 빈 문자열인지 확인
    private void isNullOrEmpty(String input, String errorMessage) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
    // ================== 공통 메서드 [E] ==================

    // ================== 로또 구입 금액 검증 메서드 [S] ==================
    // 입력 값이 숫자인지 확인
    private void isNumeric(String input) {
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }

    // 입력 값이 1000원 단위의 양수인지 확인
    private void isThousandUnitPositive(String input) {
        int amount = Integer.parseInt(input);
        if (amount <= 0 || amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위의 양수여야 합니다.");
        }
    }
    // ================== 로또 구입 금액 검증 메서드 [E] ==================

    // ================== 당첨 번호 검증 메서드 [S] ==================
    // 숫자와 쉼표를 제외한 다른 문자가 포함된 경우
    private Integer[] isInvalidCharacterWinningNumbers(String input) {
        if (!input.matches("[0-9,]+")) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자와 쉼표(,)로만 이루어져야 합니다.");
        }

        String[] numbers = input.split(",");
        Integer[] intNumbers = new Integer[numbers.length];

        for (int i = 0; i < numbers.length; i++) {
            intNumbers[i] = Integer.parseInt(numbers[i]);
        }

        return intNumbers;
    }

    // 당첨 번호의 개수가 6개가 아닌 경우
    private void isSixWinningNumbers(Integer[] numbers) {
        if (numbers.length != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
    }

    // 당첨 번호에 중복된 값이 포함된 경우
    private void checkDuplicateWinningNumbers(Integer[] numbers) {
        Set<Integer> seen = new HashSet<>();
        for (Integer number : numbers) {
            if (!seen.add(number)) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
            }
        }
    }

    // 당첨 번호에 1~45 범위 밖의 값이 포함된 경우
    private void isOutOfRangeWinningNumbers(Integer[] numbers) {
        for (Integer number : numbers) {
            if (number < 1 || number > 45) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
        }
    }
    // ================== 당첨 번호 검증 메서드 [E] ==================

    // ================== 보너스 번호 검증 메서드 [S] ==================
    // 입력 값이 숫자인지 확인
    private Integer isNumericBonusNumber(String input) {
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다.");
        }

        return Integer.parseInt(input);
    }

    // 보너스 번호가 당첨 번호에 포함된 경우
    private void isBonusNumberInWinningNumbers(Integer input, Integer[] winningNumbers) {
        for (Integer number : winningNumbers) {
            if (number.equals(input)) {
                throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호에 포함될 수 없습니다.");
            }
        }
    }

    // 보너스 번호가 1~45 범위 밖의 값이 포함된 경우
    private void isOutOfRangeBonusNumber(Integer input) {
        if (input < 1 || input > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }
    // ================== 보너스 번호 검증 메서드 [E] ==================
}
