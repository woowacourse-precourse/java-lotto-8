package lotto;

import constants.LottoErrorMessage;

import java.util.*;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        checkNumberCount(numbers);
        checkNumbersInRange(numbers);
        checkDuplicates(numbers);

        this.numbers = new ArrayList<Integer>(numbers);
        Collections.sort(this.numbers);
    }

    private void checkNumberCount(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException(LottoErrorMessage.NOT_SIX_NUMBERS);
        }
    }

    private void checkDuplicates(List<Integer> numbers) {
        int originalSize = numbers.size();
        Set<Integer> reduced = new HashSet<>(numbers);

        if (originalSize != reduced.size()) {
            throw new IllegalArgumentException(LottoErrorMessage.DUPLICATE_NUMBERS);
        }
    }

    private void checkNumbersInRange(List<Integer> numbers) {
        for (int number: numbers) {
            if (number < 1 || number > 45) {
                throw new IllegalArgumentException(LottoErrorMessage.NUMBER_OUT_OF_RANGE);
            }
        }
    }

    public List<Integer> getNumbers() {
        return List.copyOf(this.numbers);
    }
}
