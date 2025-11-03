package lotto.domain;

import java.util.Collections;
import java.util.List;

public class WinningNumbers {

    private static final int NUMBER_SIZE = 6;
    private final List<Integer> numbers;
    private final Integer bonusNumber;

    public WinningNumbers(List<Integer> numbers, Integer bonusNumber) {
        validate(numbers, bonusNumber);
        this.bonusNumber = bonusNumber;
        this.numbers = numbers;
    }

    public List<Integer> getNumbers() {
        return Collections.unmodifiableList(numbers);
    }

    public Integer getBonusNumber() {
        return bonusNumber;
    }

    private void validate(List<Integer> numbers, Integer bonusNumber) {
        validateSize(numbers);
        validateDuplicate(numbers, bonusNumber);
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != NUMBER_SIZE) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
    }

    private void validateDuplicate(List<Integer> numbers, Integer bonusNumber) {
        long distinctCount = numbers.stream()
            .distinct()
            .count();
        if (distinctCount != numbers.size() || numbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 중복된 당첨 번호가 있습니다.");
        }
    }


}
