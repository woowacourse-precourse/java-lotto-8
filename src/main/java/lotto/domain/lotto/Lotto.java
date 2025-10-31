package lotto.domain.lotto;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static lotto.domain.lotto.LottoErrorMessage.*;
import static lotto.domain.lotto.LottoRole.LOTTO_FORMAT_COUNT;

public class Lotto {

    private final Set<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = new HashSet<>(numbers);
    }

    public Set<Integer> getNumbers() {
        return Set.copyOf(numbers);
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
        boolean result = numbers.stream()
                .anyMatch((number) -> number < 1 || number > 45);

        if (result) {
            throw new IllegalArgumentException(INVALID_LOTTO_NUMBER_RANGE.getMessage());
        }
    }

    private void validateDuplicateLottoNumber(List<Integer> numbers) {
        long result = numbers.stream()
                .distinct()
                .count();

        if (numbers.size() != result) {
            throw new IllegalArgumentException(DUPLICATE_LOTTO_NUMBER.getMessage());
        }
    }

    public int matchNumberCount(Lotto buyLotto) {
        return (int) buyLotto.getNumbers().stream()
                .filter(this.numbers::contains)
                .count();
    }
}
