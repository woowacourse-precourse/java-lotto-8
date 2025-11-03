package lotto.view;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class InputValidator {

    private InputValidator() {}

    // [기능 목록 1-1] 로또 구입 금액 입력 검증: 숫자 여부, 1000원 단위 검증
    // 문자열이 숫자로만 이루어졌는지 검증
    public static int validatePurchaseAmount(String input) {
        int amount = parseInteger(input);
        validatePositive(amount);
        validateUnit(amount);
        return amount;
    }

    private static int parseInteger(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 금액은 숫자여야 합니다.");
        }
    }

    private static void validatePositive(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("[ERROR] 금액은 0보다 커야 합니다.");
        }
    }

    private static void validateUnit(int amount) {
        if (amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 금액은 1,000원 단위여야 합니다.");
        }
    }

    // [기능 1-2] 당첨 번호 검증
    public static List<Integer> validateWinningNumbers(String input) {
        List<Integer> numbers = parseCommaSeparatedNumbers(input);
        validateCount(numbers);
        validateRange(numbers);
        validateDuplication(numbers);
        return numbers;
    }

    private static List<Integer> parseCommaSeparatedNumbers(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 입력값이 비어 있습니다.");
        }

        String[] tokens = input.split(",");
        List<Integer> result = new ArrayList<>();

        for (String token : tokens) {
            try {
                int number = Integer.parseInt(token.trim());
                result.add(number);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.");
            }
        }
        return result;
    }

    private static void validateCount(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
    }

    private static void validateRange(List<Integer> numbers) {
        for (int number : numbers) {
            if (number < 1 || number > 45) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
        }
    }

    private static void validateDuplication(List<Integer> numbers) {
        Set<Integer> set = new HashSet<>(numbers);
        if (set.size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        }
    }

    // [기능 1-3] 보너스 번호 검증
    public static int validateBonusNumber(String input, List<Integer> winningNumbers) {
        int bonus = parseBonusInteger(input);
        validateBonusRange(bonus);
        validateBonusDuplication(bonus, winningNumbers);
        return bonus;
    }

    private static int parseBonusInteger(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            // 숫자 형식 오류 → 공통 문구 사용
            throw new IllegalArgumentException("[ERROR] 로또 번호는 숫자여야 합니다.");
        }
    }

    private static void validateBonusRange(int bonus) {
        if (bonus < 1 || bonus > 45) {
            // 범위 오류 → 공통 문구 사용
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private static void validateBonusDuplication(int bonus, List<Integer> winningNumbers) {
        if (winningNumbers.contains(bonus)) {
            // 보너스 전용 규칙은 보너스 전용 문구 유지
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}
