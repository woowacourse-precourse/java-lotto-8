package lotto.model.validator;

import static lotto.constant.LottoConstants.*;

import java.util.List;
import lotto.exception.DuplicateBonusNumberException;
import lotto.exception.DuplicateLottoNumbersException;
import lotto.exception.LottoNumberOutOfRangeException;
import lotto.exception.LottoNumbersSizeException;

public class LottoNumberValidator {
    public static void validateNumbers(List<Integer> numbers) {
        validateNumbersSize(numbers);
        validateNumbersDistinct(numbers);
        numbers.forEach(LottoNumberValidator::validateNumber);
    }

    public static void validateBonusNumber(int number, List<Integer> numbers) {
        validateNumber(number);
        if (numbers.contains(number)) {
            throw new DuplicateBonusNumberException();
        }
    }

    private static void validateNumber(int number) {
        if (number < MIN_NUMBER || number > MAX_NUMBER) {
            throw new LottoNumberOutOfRangeException();
        }
    }

    private static void validateNumbersSize(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBERS_SIZE) {
            throw new LottoNumbersSizeException();
        }
    }

    private static void validateNumbersDistinct(List<Integer> numbers) {
        List<Integer> distinctNumbers = numbers.stream()
                .distinct()
                .toList();

        if (distinctNumbers.size() != LOTTO_NUMBERS_SIZE) {
            throw new DuplicateLottoNumbersException();
        }
    }
}
