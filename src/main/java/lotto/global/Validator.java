package lotto.global;

import static lotto.global.Constants.LOTTO_LOWER_BOUND;
import static lotto.global.Constants.LOTTO_PRICE;
import static lotto.global.Constants.LOTTO_UPPER_BOUND;
import static lotto.global.Constants.NUMBERS_COUNT;
import static lotto.global.StringFormats.ERROR_INPUT_NULL_OR_BLANK;
import static lotto.global.StringFormats.ERROR_NOT_CONVERTIBLE_TO_INTEGER;
import static lotto.global.StringFormats.ERROR_NOT_DISTINCT_LOTTO_NUMBERS;
import static lotto.global.StringFormats.ERROR_NOT_DIVISIBLE_PURCHASE_AMOUNT;
import static lotto.global.StringFormats.ERROR_WRONG_BONUS_NUMBER;
import static lotto.global.StringFormats.ERROR_WRONG_LOTTO_NUMBERS_COUNT;
import static lotto.global.StringFormats.ERROR_WRONG_LOTTO_NUMBER_RANGE;
import static lotto.global.StringFormats.ERROR_WRONG_PRIZE_NUMBERS_COUNT;
import static lotto.global.StringFormats.ERROR_WRONG_PURCHASE_AMOUNT;

import java.util.List;

public class Validator {

    public static void validateNotNullOrBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(ERROR_INPUT_NULL_OR_BLANK);
        }
    }

    public static void validateConvertibleToInteger(String input) {
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_NOT_CONVERTIBLE_TO_INTEGER);
        }
    }

    public static void validatePurchaseAmount(int amount) {
        if (amount < LOTTO_PRICE) {
            throw new IllegalArgumentException(ERROR_WRONG_PURCHASE_AMOUNT);
        }
    }

    public static void validateDivisibleBy1000(int amount) {
        if (amount % 1000 != 0) {
            throw new IllegalArgumentException(ERROR_NOT_DIVISIBLE_PURCHASE_AMOUNT);
        }
    }

    public static void validateLottoNumbersSize(List<Integer> numbers) {
        if (numbers.size() != NUMBERS_COUNT) {
            throw new IllegalArgumentException(ERROR_WRONG_LOTTO_NUMBERS_COUNT);
        }
    }

    public static void validateLottoNumbersNotDuplicate(List<Integer> numbers) {
        long distinctNumbersCount = numbers.stream()
                .distinct()
                .count();

        if (numbers.size() != distinctNumbersCount) {
            throw new IllegalArgumentException(ERROR_NOT_DISTINCT_LOTTO_NUMBERS);
        }
    }

    public static void validateNumberInLottoRange(int number) {
        if (number < LOTTO_LOWER_BOUND || number > LOTTO_UPPER_BOUND) {
            throw new IllegalArgumentException(ERROR_WRONG_LOTTO_NUMBER_RANGE);
        }
    }

    public static void validatePrizeNumbersStringCount(List<String> candidates) {
        if (candidates.size() != NUMBERS_COUNT) {
            throw new IllegalArgumentException(ERROR_WRONG_PRIZE_NUMBERS_COUNT);
        }
    }

    public static void validatePrizeNumbersSize(List<Integer> numbers) {
        if (numbers.size() != NUMBERS_COUNT) {
            throw new IllegalArgumentException(ERROR_WRONG_PRIZE_NUMBERS_COUNT);
        }
    }

    public static void validateBonusNumberNotDuplicated(List<Integer> prizeNumbers, int bonusNumber) {
        if (prizeNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(ERROR_WRONG_BONUS_NUMBER);
        }
    }
}
