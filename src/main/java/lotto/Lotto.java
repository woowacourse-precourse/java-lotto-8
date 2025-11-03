package lotto;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lotto.domain.Constants;

public class Lotto {
    private final List<Integer> numbers;


    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException(Constants.errorMessage6);
        }

        Set<Integer> distinctNumbers = numbers.stream().collect(Collectors.toSet());
        if( distinctNumbers.size() < numbers.size()) {
            throw new IllegalArgumentException(Constants.errorMessage7);
        }

        for (Integer number: numbers) {
            if (number< 0) {
                throw new IllegalArgumentException(Constants.errorMessage8);
            }
        }
    }

    public List<Integer> getLottoNumbers () {
        return numbers;
    }
}
