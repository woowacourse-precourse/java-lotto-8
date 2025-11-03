package lotto.Model;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {

    private static final int START_NUMBER = 1;
    private static final int END_NUMBER = 45;

    private static final int NUMBERS_SIZE = 6;

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    public List<Integer> getNumbers(){
        return this.numbers;
    }

    private void validate(List<Integer> numbers) {
        validateLottoNumberCount(numbers);
        validateDuplicateNumbers(numbers);
        validateNumberRange(numbers);
    }

    private void validateLottoNumberCount(List<Integer> numbers){
        if (numbers.size() != NUMBERS_SIZE) {
            throw new IllegalArgumentException(ErrorType.INVALID_COUNT_LOTTO_NUMBERS.getMessage());
        }
    }

    private void validateDuplicateNumbers(List<Integer> numbers){
        Set<Integer> noDuplicatedNumbers = new HashSet<>(numbers);
        if (noDuplicatedNumbers.size() != numbers.size()){
            throw new IllegalArgumentException(ErrorType.DUPLICATED_LOTTO_NUMBERS.getMessage());
        }
    }

    private void validateNumberRange(List<Integer> numbers){
        for (int number : numbers){
            if (number < START_NUMBER || number > END_NUMBER){
                throw new IllegalArgumentException(ErrorType.INVALID_LOTTO_NUMBERS_RANGE.getMessage());
            }
        }
    }

}
