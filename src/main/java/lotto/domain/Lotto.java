package lotto.domain;

import java.util.List;
import java.util.stream.Collectors;
import lotto.util.ErrorMessage;
import lotto.util.Validator;

public class Lotto {
    private final static int LOTTO_SIZE = 6;
    private final static int MIN_LOTTO_NUMBER = 1;
    private final static int MAX_LOTTO_NUMBER = 45;
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers.stream().sorted().collect(Collectors.toList());
    }

    private void validate(List<Integer> numbers) {
        Validator.validateSize(numbers.size(),
            LOTTO_SIZE,
            ErrorMessage.LOTTO_SIZE_INVALID.getMessage(LOTTO_SIZE)
        );

        Validator.validateDuplicates(
            numbers,
            ErrorMessage.LOTTO_NUMBER_DUPLICATE.getMessage()
        );

        for (Integer number : numbers) {
            Validator.validateNumberRange(
                number,
                MIN_LOTTO_NUMBER,
                MAX_LOTTO_NUMBER,
                ErrorMessage.LOTTO_NUMBER_OUT_OF_RANGE
                    .getMessage(MIN_LOTTO_NUMBER, MAX_LOTTO_NUMBER)
            );
        }
    }

    public boolean isInNumbers(int number) {
        return numbers.contains(number);
    }

    public int countMatched(Lotto other) {
        int matches = 0;
        for (Integer number : numbers) {
            if (other.isInNumbers(number)) {
                matches++;
            }
        }
        return matches;
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
}
