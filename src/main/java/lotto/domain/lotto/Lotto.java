package lotto.domain.lotto;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.Comparator;
import java.util.List;

import static lotto.domain.lotto.LottoErrorMessage.*;
import static lotto.domain.lotto.LottoRole.*;

public class Lotto {

    private List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    public static Lotto getRandomLottoNumber() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                LOTTO_NUMBER_MIN_RANGE.get(),
                LOTTO_NUMBER_MAX_RANGE.get(),
                LOTTO_FORMAT_COUNT.get());
        numbers.sort(Comparator.naturalOrder());
        return new Lotto(numbers);
    }

    public List<Integer> getNumbers() {
        return List.copyOf(numbers);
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


}
