package lotto.domain.vo;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lotto.domain.entity.Lotto;
import lotto.exception.ErrorCode;
import lotto.exception.InvalidInputException;

public class WinningLotto {
    private final List<Integer> numbers;
    private final int bonus;

    public WinningLotto(List<Integer> numbers, int bonus) {
        validateNumbers(numbers);
        validateBonus(numbers, bonus);
        this.numbers = numbers.stream()
                .sorted()
                .collect(Collectors.toList());
        this.bonus = bonus;
    }

    private void validateNumbers(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new InvalidInputException(ErrorCode.INVALID_LOTTO_NUMBER_COUNT);
        }

        for (Integer num : numbers) {
            new LottoNumber(num);
        }

        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new InvalidInputException(ErrorCode.INVALID_LOTTO_DUPLICATE);
        }
    }

    private void validateBonus(List<Integer> numbers, int bonus) {
        new LottoNumber(bonus);

        if (numbers.contains(bonus)) {
            throw new InvalidInputException(ErrorCode.INVALID_LOTTO_DUPLICATE);
        }
    }

    public int matchCount(Lotto lotto) {
        Set<Integer> winSet = winNumberSet();
        return countMatches(lotto, winSet);
    }

    public boolean isBonusMatched(Lotto lotto) {
        return lotto.numbers().contains(bonus);
    }

    public List<Integer> numbers() {
        return numbers;
    }

    public int bonus() {
        return bonus;
    }

    private Set<Integer> winNumberSet() {
        return new HashSet<>(numbers);
    }

    private int countMatches(Lotto lotto, Set<Integer> winSet) {
        int count = 0;
        for (Integer n : lotto.numbers()) {
            if (winSet.contains(n)) {
                count++;
            }
        }
        return count;
    }
}
