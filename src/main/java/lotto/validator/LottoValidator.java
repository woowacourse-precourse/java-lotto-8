package lotto.validator;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import lotto.domain.constant.Errors;
import lotto.domain.constant.Numbers;

public class LottoValidator {
    public static void validateLottoNumbers(List<Integer> numbers) {
        if (numbers.size() != Numbers.LOTTO_NUMBERS_COUNT) {
            throw new IllegalArgumentException(Errors.NUMBER_SIZE);
        }
        if (!isNumberInRange(numbers)) {
            throw new IllegalArgumentException(Errors.NUMBER_RANGE);
        }
        if (!isUnique(numbers)) {
            throw new IllegalArgumentException(Errors.NUMBER_DUPLICATE);
        }
    }

    public static void validateMoney(int amount) {
        if (amount < Numbers.LOTTO_PRICE) {
            throw new IllegalArgumentException(Errors.MONEY_MIN);
        }
        if (amount % Numbers.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(Errors.MONEY_UNIT);
        }
    }

    public static void validateWinningNumbers(List<Integer> winningNumbers) {
        if (winningNumbers == null || winningNumbers.isEmpty()) {
            throw new IllegalArgumentException(Errors.WINNING_NUMBER_NULL);
        }
        if (winningNumbers.size() != Numbers.LOTTO_NUMBERS_COUNT) {
            throw new IllegalArgumentException(Errors.WINNING_NUMBER_SIZE);
        }

        for (int winningNumber : winningNumbers) {
            requireRange(winningNumber);
        }
        if (!isUnique(winningNumbers)) {
            throw new IllegalArgumentException(Errors.WINNING_NUMBER_DUPLICATE);
        }
    }

    public static void validateWinningAndBonusNumbers(Set<Integer> winningNumbers, int winningBonusNumber) {
        for (int n : winningNumbers) {
            requireRange(n);
        }
        requireRange(winningBonusNumber);

        if (winningNumbers.contains(winningBonusNumber)) {
            throw new IllegalArgumentException(Errors.WINNING_BONUS_DUPLICATE);
        }
    }

    public static void requireRange(int number) {
        if (number < Numbers.MIN_NUMBER || number > Numbers.MAX_NUMBER) {
            throw new IllegalArgumentException(Errors.WINNING_BONUS_NUMBER_RANGE);
        }
    }

    private static boolean isNumberInRange(List<Integer> numbers) {
        for (int n : numbers) {
            if (n < Numbers.MIN_NUMBER || n > Numbers.MAX_NUMBER) {
                return false;
            }
        }
        return true;
    }

    private static boolean isUnique(List<Integer> numbers) {
        return new TreeSet<>(numbers).size() == Numbers.LOTTO_NUMBERS_COUNT;
    }
}
