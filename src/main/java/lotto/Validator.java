package lotto;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Validator {

    // --- 구매 관련 ---
    public static int validatePrice(String inputMoney) {
        int price = validateIsNumber(inputMoney); // 숫자인지 검증
        validateThousandUnit(price);              // 1,000원 단위 검증
        validateMinimumPrice(price);              // 1,000원 이상 검증
        return price;
    }

    private static int validateIsNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }

    private static void validateThousandUnit(int price) {
        if (price % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위로 입력해야 합니다.");
        }
    }

    private static void validateMinimumPrice(int price) {
        if (price < 1000) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 이상이어야 합니다.");
        }
    }


    // --- 로또 번호 관련 ---
    public static void validateLotto(List<Integer> numbers) {
        validateSize(numbers);
        validateDuplicates(numbers);
        validateRange(numbers);
    }

    public static List<Integer> validateNumbers(String input) {

        List<String> numberStrings = Arrays.asList(input.split(","));

        List<Integer> numbers = numberStrings.stream()
                .map(Validator::validateIsSingleNumber) // 각 요소가 유효한 숫자인지 검사
                .collect(Collectors.toList());

        validateSize(numbers);
        validateDuplicates(numbers);
        validateRange(numbers);

        return numbers;
    }

    public static int validateNumber(String number) {
        int num;
        try {
            num = Integer.parseInt(number);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다.");
        }

        if (num < 1 || num > 45) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        return num;
    }

    // 번호 개수
    private static void validateSize(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    // 번호 중복
    private static void validateDuplicates(List<Integer> numbers) {
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    // 번호 범위
    private static void validateRange(List<Integer> numbers) {
        boolean isAllInRange = numbers.stream()
                .allMatch(number -> number >= 1 && number <= 45);

        if (!isAllInRange) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    // 개별 문자열 요소가 유효한 숫자인지 검증
    private static Integer validateIsSingleNumber(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 숫자여야 합니다.");
        }
    }

    public static void validateDuplicateBonus(List<Integer> winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}
