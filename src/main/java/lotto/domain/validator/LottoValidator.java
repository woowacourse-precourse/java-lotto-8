package lotto.domain.validator;

import static lotto.domain.Lotto.SIZE;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.domain.Lotto;
import lotto.global.error.ErrorMessages;

public class LottoValidator {

    public static void validate(List<Integer> numbers) {
        validateNotNullOrEmpty(numbers);
        validateSizeIsSix(numbers);
        validateNoDuplicateNumbers(numbers);
        validateNumberRange(numbers);
    }

    public static void validateNotNullOrEmpty(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            throw new IllegalArgumentException(
                    ErrorMessages.LOTTO_NULL_OR_EMPTY.getMessage());
        }
    }

    public static void validateSizeIsSix(List<Integer> numbers) {
        if (numbers.size() != SIZE) {
            throw new IllegalArgumentException(
                    ErrorMessages.LOTTO_NUMBER_SIZE_INVALID.getMessage());
        }
    }

    public static void validateNoDuplicateNumbers(List<Integer> numbers) {
        Set<Integer> unique = new HashSet<>(numbers);
        if (unique.size() != numbers.size()) {
            throw new IllegalArgumentException(
                    ErrorMessages.LOTTO_NUMBER_DUPLICATED.getMessage());
        }
    }

    public static void validateNumberRange(List<Integer> numbers) {
        boolean invalid = numbers.stream().anyMatch(num -> num < Lotto.MIN_NUMBER || num > Lotto.MAX_NUMBER);
        if (invalid) {
            throw new IllegalArgumentException(
                    ErrorMessages.LOTTO_NUMBER_OUT_OF_RANGE.getMessage());
        }
    }

    public static void validateLottosNotNullOrEmpty(List<Lotto> lottos) {
        if (lottos == null || lottos.isEmpty()) {
            throw new IllegalArgumentException(
                    ErrorMessages.LOTTOS_NULL_OR_EMPTY.getMessage());
        }
    }

}
