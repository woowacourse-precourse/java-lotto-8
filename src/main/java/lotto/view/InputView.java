package lotto.view;

import static lotto.global.Constants.LOTTO_LOWER_BOUND;
import static lotto.global.Constants.LOTTO_PRICE;
import static lotto.global.Constants.LOTTO_UPPER_BOUND;
import static lotto.global.StringFormats.ERROR_INPUT_NULL_OR_BLANK;
import static lotto.global.StringFormats.ERROR_NOT_CONVERTIBLE_TO_INTEGER;
import static lotto.global.StringFormats.ERROR_NOT_DIVISIBLE_PURCHASE_AMOUNT;
import static lotto.global.StringFormats.ERROR_WRONG_BONUS_NUMBER;
import static lotto.global.StringFormats.ERROR_WRONG_LOTTO_NUMBER_RANGE;
import static lotto.global.StringFormats.ERROR_WRONG_PRIZE_NUMBERS_COUNT;
import static lotto.global.StringFormats.ERROR_WRONG_PURCHASE_AMOUNT;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;

public class InputView {

    public int readLottoPurchaseAmount() {
        String input = Console.readLine();
        validateNotNullOrBlank(input);
        validateConvertibleToInteger(input);

        int lottoPurchaseAmount = Integer.parseInt(input);
        validatePurchaseAmount(lottoPurchaseAmount);
        validateDivisibleBy1000(lottoPurchaseAmount);

        return lottoPurchaseAmount;
    }

    public List<Integer> readPrizeNumbers() {
        String input = Console.readLine();
        validateNotNullOrBlank(input);

        List<String> candidates = Arrays.stream(input.split(","))
                .toList();

        validatePrizeNumbersCount(candidates);
        for (String candidate : candidates) {
            validateConvertibleToInteger(candidate);
            int prizeNumber = Integer.parseInt(candidate);
            validateNumberInLottoRange(prizeNumber);
        }

        return candidates.stream()
                .map(Integer::parseInt)
                .toList();
    }

    public int readBonusNumber(List<Integer> prizeNumbers) {
        String input = Console.readLine();
        validateNotNullOrBlank(input);
        validateConvertibleToInteger(input);

        int bonusNumber = Integer.parseInt(input);
        validateNumberInLottoRange(bonusNumber);
        validateBonusNumberNotOverlaps(prizeNumbers, bonusNumber);

        return bonusNumber;
    }

    private void validateNotNullOrBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(ERROR_INPUT_NULL_OR_BLANK);
        }
    }

    private void validateConvertibleToInteger(String input) {
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_NOT_CONVERTIBLE_TO_INTEGER);
        }
    }

    private void validateDivisibleBy1000(int input) {
        if (input % 1000 != 0) {
            throw new IllegalArgumentException(ERROR_NOT_DIVISIBLE_PURCHASE_AMOUNT);
        }
    }

    private void validatePrizeNumbersCount(List<String> candidates) {
        if (candidates.size() != 6) {
            throw new IllegalArgumentException(ERROR_WRONG_PRIZE_NUMBERS_COUNT);
        }
    }

    private void validateNumberInLottoRange(int input) {
        if (input < LOTTO_LOWER_BOUND || input > LOTTO_UPPER_BOUND) {
            throw new IllegalArgumentException(ERROR_WRONG_LOTTO_NUMBER_RANGE);
        }
    }

    private void validateBonusNumberNotOverlaps(List<Integer> prizeNumbers, int bonusNumber) {
        if (prizeNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(ERROR_WRONG_BONUS_NUMBER);
        }
    }

    private void validatePurchaseAmount(int input) {
        if (input < LOTTO_PRICE) {
            throw new IllegalArgumentException(ERROR_WRONG_PURCHASE_AMOUNT);
        }
    }
}
