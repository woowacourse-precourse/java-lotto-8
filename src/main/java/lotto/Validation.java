package lotto;

import java.util.Arrays;
import java.util.List;

public class Validation {

    static int validateAmount(String s) {
        String v = s.replaceAll("[ ,]+", "");
        if (!v.matches("[0-9]+")) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 자연수여야 합니다.");
        }
        int amount = Integer.parseInt(v);
        if (amount <= 0 || amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위의 자연수여야 합니다.");
        }
        return amount / 1000;
    }

    static List<Integer> validateUserNumbers(String s) {
        List<String> userNumbers = Arrays.stream(s.replaceAll("[ ]+", "").split(","))
                .filter(t -> !t.isEmpty())
                .toList();
        validateIsAllNumber(userNumbers);
        List<Integer> numbers = userNumbers.stream()
                .map(Integer::parseInt)
                .toList();
        validateHasSixNumbers(numbers);
        validateIsAllUnique(numbers);
        validateIsAllInRange(numbers);
        return numbers.stream()
                .sorted()
                .toList();
    }

    static int validateBonusNumber(String s, List<Integer> userNumbers) {
        String v = s.trim();
        if (!v.matches("[0-9]+")) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 자연수여야 합니다.");
        }
        int bonusNumber = Integer.parseInt(v);
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        if (userNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 로또 번호와 중복될 수 없습니다.");
        }
        return bonusNumber;
    }

    static void validateIsAllNumber(List<String> numbers) {
        boolean hasNonDigit = numbers.stream().anyMatch(n -> !n.matches("[0-9]+"));
        if (hasNonDigit) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 숫자여야 합니다.");
        }
    }

    static void validateIsAllUnique(List<Integer> numbers) { // 중복 X
        long distinct = numbers.stream().distinct().count();
        if (distinct != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 중복된 번호가 있습니다.");
        }
    }

    static void validateHasSixNumbers(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개가 입력되어야 합니다.");
        }
    }

    static void validateIsAllInRange(List<Integer> numbers) { // 1~ 45
        boolean outOfRange = numbers.stream().anyMatch(n -> n < 1 || n > 45);
        if (outOfRange) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }
}
