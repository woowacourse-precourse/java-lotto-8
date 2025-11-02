package lotto.domain;

import static lotto.common.LottoConstants.LOTTO_NUMBER_COUNT;
import static lotto.common.LottoConstants.LOTTO_NUMBER_MAX;
import static lotto.common.LottoConstants.LOTTO_NUMBER_MIN;

import java.util.HashSet;
import java.util.List;
import lotto.error.ErrorMessage;
import lotto.view.LottoPrinter;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        validateSize(numbers);
        validateRange(numbers);
        validateDuplication(numbers);
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOTTO_SIZE.message());
        }
    }

    private void validateRange(List<Integer> numbers) {
        boolean hasInvalidNumber = numbers.stream()
                .anyMatch(this::isOutOfRange);

        if (hasInvalidNumber) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOTTO_RANGE.message());
        }
    }

    private boolean isOutOfRange(int number) {
        return number < LOTTO_NUMBER_MIN
                || number > LOTTO_NUMBER_MAX;
    }

    private void validateDuplication(List<Integer> numbers) {
        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOTTO_DUPLICATE.message());
        }
    }

    public MatchCount countMatches(LottoNumbers winningNumbers) {
        int count = (int) numbers.stream()
                .filter(winningNumbers::hasNumber)
                .count();
        return new MatchCount(count);
    }

    public boolean matches(BonusNumber bonusNumber) {
        return bonusNumber.isIn(numbers);
    }

    public void printSortedOn(LottoPrinter printer) {
        List<Integer> sortedNumbers = numbers.stream()
                .sorted()
                .toList();
        printer.print(sortedNumbers);
    }
}