package lotto.domain;

import java.util.Collections;
import java.util.List;
import lotto.common.ErrorMessage;
import lotto.common.LottoConstants;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        validateLottoCount(numbers);
        validateLottoNumberRange(numbers);
        validateDuplicatedNumber(numbers);
    }

    private void validateLottoCount(List<Integer> numbers) {
        if (numbers.size() != LottoConstants.LOTTO_COUNT) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOTTO_COUNT.getMessage());
        }
    }

    private void validateLottoNumberRange(List<Integer> numbers) {
        if (numbers.stream().anyMatch(number -> number < LottoConstants.LOTTO_MIN_NUMBER || number > LottoConstants.LOTTO_MAX_NUMBER)) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOTTO_RANGE.getMessage());
        }
    }

    private void validateDuplicatedNumber(List<Integer> numbers) {
        if (numbers.stream().distinct().count() != LottoConstants.LOTTO_COUNT) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATED_LOTTO_NUMBER.getMessage());
        }
    }

    public List<Integer> getNumbers() {
        return Collections.unmodifiableList(numbers);
    }

    // TODO: 추가 기능 구현
}
