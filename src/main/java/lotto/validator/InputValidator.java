package lotto.validator;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class InputValidator {

    private static final int LOTTO_PRICE = 1000;
    private static final int LOTTO_NUMBER_COUNT = 6;
    private static final int MIN_LOTTO_NUMBER = 1;
    private static final int MAX_LOTTO_NUMBER = 45;
    private static final String COMMA_DELIMITER = ",";

    // 유틸리티 클래스이므로 인스턴스화 방지
    private InputValidator() {}

    public static void validatePurchaseAmount(String input) {
        int amount = parseNumeric(input, "[ERROR] 구입 금액은 숫자여야 합니다.");
        validateIsPositive(amount, "[ERROR] 구입 금액은 0보다 커야 합니다.");
        validateIsThousandUnit(amount);
    }

    public static void validateWinningNumbers(String input) {
        validateNoTrailingComma(input);
        List<String> numberStrings = Arrays.asList(input.split(COMMA_DELIMITER));
        
        validateLottoNumberCount(numberStrings);
        List<Integer> numbers = parseNumbers(numberStrings);
        validateNumbersRange(numbers);
        validateNoDuplicates(numbers);
    }

    public static void validateBonusNumber(String input) {
        int bonusNumber = parseNumeric(input, "[ERROR] 보너스 번호는 숫자여야 합니다.");
        validateNumberRange(bonusNumber);
    }

    private static int parseNumeric(String input, String errorMessage) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
    
    private static void validateNumberRange(int number) {
        if (number < MIN_LOTTO_NUMBER || number > MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private static void validateIsPositive(int amount, String errorMessage) {
        if (amount <= 0) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    private static void validateIsThousandUnit(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    private static void validateNoTrailingComma(String input) {
        if (input.endsWith(COMMA_DELIMITER)) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호 입력이 쉼표(,)로 끝날 수 없습니다.");
        }
    }
    
    private static void validateLottoNumberCount(List<String> numberStrings) {
        if (numberStrings.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
    }

    private static List<Integer> parseNumbers(List<String> numberStrings) {
        try {
            return numberStrings.stream()
                    .map(str -> parseNumeric(str, "[ERROR] 당첨 번호는 숫자로만 구성되어야 합니다."))
                    .collect(Collectors.toList());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 유효한 숫자로만 구성되어야 합니다.");
        }
    }

    private static void validateNumbersRange(List<Integer> numbers) {
        for (int number : numbers) {
            validateNumberRange(number);
        }
    }

    private static void validateNoDuplicates(List<Integer> numbers) {
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호에 중복된 숫자가 있습니다.");
        }
    }
}