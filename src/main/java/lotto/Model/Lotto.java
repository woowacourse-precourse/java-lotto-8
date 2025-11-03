package lotto.Model;

import static lotto.Constant.LottoConstant.*;

import java.util.ArrayList;
import java.util.List;
import lotto.Utils.ErrorMessages;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = new ArrayList<>(numbers);
        sortNumbers();
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBER_COUNT.getValue()) {
            throw new IllegalArgumentException(
                ErrorMessages.INVALID_LOTTO_NUMBER_COUNT);
        }
        if (!numbers.stream().allMatch(num -> num >= MIN_LOTTO_NUMBER.getValue()
            && num <= MAX_LOTTO_NUMBER.getValue())) {
            throw new IllegalArgumentException(
                ErrorMessages.INVALID_LOTTO_NUMBER_RANGE);
        }
        if (numbers.stream().distinct().count() != LOTTO_NUMBER_COUNT.getValue()) {
            throw new IllegalArgumentException(
                ErrorMessages.DUPLICATE_LOTTO_NUMBERS);
        }
    }

    private void sortNumbers() {
        numbers.sort(Integer::compareTo);
    }

    public List<Integer> getNumbers() {
        return new ArrayList<>(numbers);
    }

    public Rank getRank(List<Integer> winningNumbers, int bonusNumber) {
        int matchCount = Math.toIntExact(numbers.stream()
            .filter(winningNumbers::contains)
            .count());

        boolean bonusMatch = numbers.contains(bonusNumber);

        return Rank.getMatchRank(matchCount, bonusMatch);

    }
}
