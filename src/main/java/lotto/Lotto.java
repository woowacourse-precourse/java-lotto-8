package lotto;

import constants.LottoErrorMessage;
import constants.LottoSettingConstants;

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
        if (numbers.size() != LottoSettingConstants.LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(LottoErrorMessage.NOT_LOTTO_NUMBER_COUNT);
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
        for (int number : numbers) {
            if (number < LottoSettingConstants.LOTTO_NUMBER_MIN || number > LottoSettingConstants.LOTTO_NUMBER_MAX) {
                throw new IllegalArgumentException(LottoErrorMessage.NUMBER_OUT_OF_RANGE);
            }
        }
    }

    public List<Integer> getNumbers() {
        return List.copyOf(this.numbers);
    }
}
