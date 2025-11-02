package lotto.domain;

import static lotto.common.constants.ErrorMessage.ERROR_DUPLICATED;
import static lotto.common.constants.ErrorMessage.ERROR_RANGE;
import static lotto.common.constants.ErrorMessage.ERROR_SIZE;
import static lotto.common.constants.LottoConstant.LOTTO_MAX_NUMBER;
import static lotto.common.constants.LottoConstant.LOTTO_MIN_NUMBER;
import static lotto.common.constants.LottoConstant.LOTTO_SIZE;
import static lotto.common.exception.ExceptionFactory.illegalArgumentException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public record LottoNumbers(List<Integer> numbers) {

    public LottoNumbers {
        validateNumbers(numbers);
        List<Integer> copiedNumbers = new ArrayList<>(numbers);
        Collections.sort(copiedNumbers);
        numbers = List.copyOf(copiedNumbers);
    }

    private static void validateNumbers(List<Integer> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw illegalArgumentException(ERROR_SIZE);
        }

        if (numbers.stream().anyMatch(number -> number < LOTTO_MIN_NUMBER || number > LOTTO_MAX_NUMBER)) {
            throw illegalArgumentException(ERROR_RANGE);
        }

        Set<Integer> distinctNumbers = new HashSet<>(numbers);
        if (distinctNumbers.size() != numbers.size()) {
            throw illegalArgumentException(ERROR_DUPLICATED);
        }
    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }

    public int countMatches(LottoNumbers otherNumbers) {
        return (int) numbers.stream().filter(otherNumbers::contains).count();
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
}
