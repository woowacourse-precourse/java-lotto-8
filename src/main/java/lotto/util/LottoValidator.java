package lotto.util;

import lotto.constants.ErrorMessage;
import lotto.constants.LottoGameConstants;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class LottoValidator {

    private LottoValidator() {
    }

    public static void validatePurchaseAmountRules(int amount) {
        validateAmountIsPositive(amount);
        validateAmountIsDivisible(amount);
    }

    public static void validateLottoNumbersRules(List<Integer> numbers) {
        validateNumberRules(numbers);
    }

    public static void validateBonusNumberRules(int bonusNumber, List<Integer> winningNumbers) {
        validateNumberInRange(bonusNumber);
        validateBonusNumberNotDuplicated(bonusNumber, winningNumbers);
    }

    private static void validateNumberRules(List<Integer> numbers) {
        validateNumbersCount(numbers);
        validateNumbersInRange(numbers);
        validateNumbersNoDuplicates(numbers);
    }

    private static void validateAmountIsPositive(int amount) {
        if (amount <= LottoGameConstants.MIN_PURCHASE_AMOUNT) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.AMOUNT_NOT_POSITIVE);
        }
    }

    private static void validateAmountIsDivisible(int amount) {
        if (amount % LottoGameConstants.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.AMOUNT_NOT_DIVISIBLE);
        }
    }

    private static void validateNumbersCount(List<Integer> numbers) {
        if (numbers.size() != LottoGameConstants.LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.NUMBERS_COUNT_INVALID);
        }
    }

    private static void validateNumbersInRange(List<Integer> numbers) {
        for (int number : numbers) {
            validateNumberInRange(number);
        }
    }

    private static void validateNumberInRange(int number) {
        if (number < LottoGameConstants.LOTTO_NUMBER_MIN || number > LottoGameConstants.LOTTO_NUMBER_MAX) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.NUMBERS_OUT_OF_RANGE);
        }
    }

    private static void validateNumbersNoDuplicates(List<Integer> numbers) {
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.NUMBERS_DUPLICATED);
        }
    }

    private static void validateBonusNumberNotDuplicated(int bonusNumber, List<Integer> winningNumbers) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.BONUS_NUMBER_DUPLICATED);
        }
    }

}