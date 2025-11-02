package lotto.domain.model;

import lotto.util.ErrorMessage;
import lotto.util.LottoConstants;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class WinningNumber {

    private final List<Integer> numbers;
    private final int bonusNumber;

    public WinningNumber(List<Integer> numbers, int bonusNumber) {
        validate(numbers, bonusNumber);
        this.numbers = numbers.stream()
                .sorted()
                .toList();
        this.bonusNumber = bonusNumber;
    }

    private void validate(List<Integer> numbers, int bonus) {
        if (numbers == null || numbers.size() != LottoConstants.LOTTO_NUMBER_SIZE) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_WINNING_NUMBER_COUNT.getMessage());
        }
        if (!isAllInRange(numbers) || bonus < LottoConstants.LOTTO_MIN_NUMBER || bonus > LottoConstants.LOTTO_MAX_NUMBER) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_WINNING_NUMBER_OUT_OF_RANGE.getMessage());
        }
        if (hasDuplicate(numbers)) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATE_WINNING_NUMBER.getMessage());
        }
        if (numbers.contains(bonus)) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATE_BONUS_NUMBER.getMessage());
        }
    }

    private boolean isAllInRange(List<Integer> numbers) {
        return numbers.stream()
                .allMatch(n -> n >= LottoConstants.LOTTO_MIN_NUMBER && n <= LottoConstants.LOTTO_MAX_NUMBER);
    }

    private boolean hasDuplicate(List<Integer> numbers) {
        return Set.copyOf(numbers).size() != numbers.size();
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public int getBonusNumber() {
        return bonusNumber;
    }
}
