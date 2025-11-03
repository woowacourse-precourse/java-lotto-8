package lotto.model;

import java.util.List;
import java.util.stream.Collectors;
import lotto.exception.LottoErrorType;

public class Lotto {
    private static final int MAX_LOTTO_SIZE = 6;
    private final List<LottoNumber> numbers;
    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers.stream()
                .map(LottoNumber::new)
                .sorted()
                .toList();
    }

    private void validate(List<Integer> numbers) {
        validateSize(numbers);
        validateDuplication(numbers);
    }

    private void validateDuplication(List<Integer> numbers) {
        int distinctSize = (int) numbers.stream()
                .distinct()
                .count();
        if (distinctSize != numbers.size()) {
            throw LottoErrorType.LOTTO_SIZE_EXCEPTION.makeException();
        }
    }

    private static void validateSize(List<Integer> numbers) {
        if (numbers.size() != MAX_LOTTO_SIZE) {
            throw new IllegalArgumentException();
        }
    }
    public int getSameNumberCount(Lotto lotto) {
        return (int) this.numbers.stream()
                .filter(lotto.numbers::contains)
                .count();
    }

    public boolean hasNumber(LottoNumber number) {
        return this.numbers.contains(number);
    }

    public List<Integer> getNumbers() {
        return numbers.stream()
                .map(LottoNumber::number)
                .toList();
    }


    @Override
    public String toString() {
        return numbers.stream()
                .map(LottoNumber::number)
                .map(String::valueOf)
                .collect(Collectors.joining(", ", "[", "]"));
    }
}
