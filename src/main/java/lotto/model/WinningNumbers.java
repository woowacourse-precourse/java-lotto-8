package lotto.model;

import java.util.Collections;
import java.util.List;
import lotto.validator.WinningNumbersValidator;

public class WinningNumbers {
    private final List<Integer> numbers;
    private final int bonusNumber;

    private WinningNumbers(List<Integer> numbers, int bonusNumber) {
        WinningNumbersValidator.getInstance().validate(numbers);
        this.numbers = numbers;
        this.bonusNumber = bonusNumber;
    }

    public static WinningNumbers of(final List<Integer> numbers, final int bonusNumber) {
        return new WinningNumbers(numbers, bonusNumber);
    }

    public List<Integer> getNumbers() {
        return Collections.unmodifiableList(numbers);
    }

    public int getBonusNumber() {
        return bonusNumber;
    }
}
