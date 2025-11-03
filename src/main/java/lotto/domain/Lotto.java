package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.constants.ErrorMessage;
import lotto.constants.LottoConfig;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        int lottoSize = LottoConfig.LOTTO_SIZE.getValue();

        if (numbers.size() != lottoSize) {
            throw new IllegalArgumentException(
                    ErrorMessage.WINNING_NUMBER_INVALID_FORMAT.format(lottoSize)
            );
        }

        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != lottoSize) {
            throw new IllegalArgumentException(
                    ErrorMessage.WINNING_NUMBER_DUPLICATED.getMessage()
            );
        }

        for (int number : numbers) {
            validateNumberRange(number);
        }
    }

    public static void validateNumberRange(int number) {
        int min = LottoConfig.MIN_NUMBER.getValue();
        int max = LottoConfig.MAX_NUMBER.getValue();

        if (number < min || number > max) {
            throw new IllegalArgumentException(
                    ErrorMessage.NUMBER_OUT_OF_RANGE.format(min, max)
            );
        }
    }
    public boolean contains(int number) {
        return this.numbers.contains(number);
    }

    public int countMatchingNumbers(Lotto other) {
        return (int) this.numbers.stream()
                .filter(other.numbers::contains)
                .count();
    }


    public List<Integer> getNumbers() {
        return List.copyOf(this.numbers);
    }

}
