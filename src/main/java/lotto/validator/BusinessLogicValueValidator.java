package lotto.validator;

import java.util.HashSet;
import java.util.List;

public class BusinessLogicValueValidator {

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
        if (number < 1 || number > 45) {
            throw new IllegalArgumentException("[ERROR] 범위를 벗어난 로또 번호 입니다.");
        }
    }

    public static void validateRepetition(List<Integer> numbers) {
        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR} 중복된 번호가 존재합니다.");
        }
    }

    public static void validateNumOfLotto(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    public static void validatePurchaseAmount(int purchaseAmount) {
        if (purchaseAmount % 1000 != 0 || purchaseAmount <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위의 양수여야 합니다.");
        }
    }
}
