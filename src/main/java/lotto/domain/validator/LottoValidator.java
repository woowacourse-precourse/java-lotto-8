package lotto.domain.validator;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LottoValidator {

    private static final int LOTTO_SIZE = 6;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private static final int UNIT = 1000;

    private LottoValidator() {}

    public static void validatePurchaseAmount(int amount) {
        if (amount <= 0 || amount % UNIT != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_AMOUNT);
        }
    }

    public static void validateLottoNumbers(List<Integer> numbers) {
        validateSize(numbers);
        validateRange(numbers);
        validateDuplicate(numbers);
    }

    private static void validateSize(List<Integer> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_SIZE);
        }
    }

    private static void validateRange(List<Integer> numbers) {
        boolean invalid = numbers.stream().anyMatch(n -> n < MIN_NUMBER || n > MAX_NUMBER);
        if (invalid) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_RANGE);
        }
    }

    private static void validateDuplicate(List<Integer> numbers) {
        Set<Integer> unique = new HashSet<>(numbers);
        if (unique.size() != numbers.size()) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATE_NUMBER);
        }
    }

    public static void validateBonusNumber(int bonus, List<Integer> winningNumbers) {
        if (bonus < MIN_NUMBER || bonus > MAX_NUMBER) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_RANGE);
        }
        if (winningNumbers.contains(bonus)) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATE_BONUS);
        }
    }
}
