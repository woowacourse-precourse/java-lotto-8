package lotto.domain.lotto;

import java.util.List;
import java.util.TreeSet;

import static lotto.domain.lotto.LottoErrorMessage.*;
import static lotto.domain.lotto.LottoRole.*;

public class Lotto {

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = List.copyOf(new TreeSet<>(numbers));
    }

    public List<Integer> getNumbers() {
        return List.copyOf(numbers);
    }

    public int matchNumberCount(Lotto buyLotto) {
        return (int) buyLotto.getNumbers().stream()
                .filter(this.numbers::contains)
                .count();
    }

    private void validate(List<Integer> numbers) {
        validateLottoFormat(numbers);
        validateLottoNumber(numbers);
        validateDuplicateLottoNumber(numbers);
    }

    private void validateLottoFormat(List<Integer> numbers) {
        if (numbers.size() != LOTTO_FORMAT_COUNT.get()) {
            throw new IllegalArgumentException(INVALID_LOTTO_FORMAT.getMessage());
        }
    }

    private void validateLottoNumber(List<Integer> numbers) {
        if (isNumberRangeOver(numbers)) {
            throw new IllegalArgumentException(INVALID_LOTTO_NUMBER_RANGE.getMessage());
        }
    }

    private void validateDuplicateLottoNumber(List<Integer> numbers) {
        if (numbers.size() != distinctNumbers(numbers)) {
            throw new IllegalArgumentException(DUPLICATE_LOTTO_NUMBER.getMessage());
        }
    }

    private long distinctNumbers(List<Integer> numbers) {
        return numbers.stream()
                .distinct()
                .count();
    }

    private boolean isNumberRangeOver(List<Integer> numbers) {
        return numbers.stream()
                .anyMatch((number) -> number < LOTTO_NUMBER_MIN_RANGE.get() || number > LOTTO_NUMBER_MAX_RANGE.get());
    }
}
