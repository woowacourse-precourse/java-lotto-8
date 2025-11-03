package lotto.domain;

import java.util.List;
import java.util.stream.Collectors;
import lotto.util.ErrorMessage;
import lotto.util.Validator;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers.stream().sorted().collect(Collectors.toList());
    }

    private void validate(List<Integer> numbers) {
        Validator.validateSize(numbers.size(),
            LottoConfig.LOTTO_SIZE,
            ErrorMessage.LOTTO_SIZE_INVALID.getMessage(LottoConfig.LOTTO_SIZE)
        );

        Validator.validateDuplicates(
            numbers,
            ErrorMessage.LOTTO_NUMBER_DUPLICATE.getMessage()
        );

        for (Integer number : numbers) {
            Validator.validateNumberRange(
                number,
                LottoConfig.MIN_LOTTO_NUMBER,
                LottoConfig.MAX_LOTTO_NUMBER,
                ErrorMessage.LOTTO_NUMBER_OUT_OF_RANGE
                    .getMessage(LottoConfig.MIN_LOTTO_NUMBER, LottoConfig.MAX_LOTTO_NUMBER)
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
