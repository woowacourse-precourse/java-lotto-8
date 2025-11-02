package lotto.validator;

import lotto.model.LottoNumber;
import lotto.util.ErrorMessage;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LottoValidator {

    public static void validateAmount(String input) {
        int amount;
        try {
            amount = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER);
        }

        if (amount <= 0 || amount % 1000 != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_AMOUNT);
        }
        if (amount > 100_000_000) {
            throw new IllegalArgumentException(ErrorMessage.EXCEED_MAX_AMOUNT);
        }
    }

    public static List<Integer> validateWinningNumbers(String input) {
        List<Integer> numbers;
        try {
            numbers = Arrays.stream(input.split(","))
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER);
        }

        if (numbers.size() != 6) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_WINNING_COUNT);
        }
        if (numbers.stream().distinct().count() != 6) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATE_WINNING_NUMBER);
        }

        numbers.forEach(LottoNumber::validate);
        return numbers;
    }

    public static int validateBonusNumber(String input, List<Integer> winningNumbers) {
        int bonus;
        try {
            bonus = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER);
        }

        if (bonus < 1 || bonus > 45) {
            throw new IllegalArgumentException(ErrorMessage.BONUS_OUT_OF_RANGE);
        }
        if (winningNumbers.contains(bonus)) {
            throw new IllegalArgumentException(ErrorMessage.BONUS_DUPLICATE);
        }
        return bonus;
    }
}
