package lotto.domain;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;
import lotto.util.ErrorMessage;

public final class WinningNumbers {
    private static final int REQUIRED_SIZE = 6;

    private final List<Integer> numbers;
    private final int bonus;

    public WinningNumbers(List<Integer> numbers, int bonus) {
        validateNumbers(numbers);
        validateBonus(bonus, numbers);
        this.numbers = numbers.stream().sorted().toList();
        this.bonus = bonus;
    }

    public List<Integer> numbers() {
        return numbers;
    }

    public int bonus() {
        return bonus;
    }

    private void validateNumbers(List<Integer> numbers) {
        if (numbers.size() != REQUIRED_SIZE) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX + "당첨 번호는 " + REQUIRED_SIZE + "개여야 합니다.");
        }
        boolean outOfRange = numbers.stream()
                .anyMatch(n -> n < LottoNumber.MIN_VALUE || n > LottoNumber.MAX_VALUE);
        if (outOfRange) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX +
                    "로또 번호는 " + LottoNumber.MIN_VALUE + "부터 " + LottoNumber.MAX_VALUE + " 사이의 숫자여야 합니다.");
        }
        Set<Integer> unique = new TreeSet<>(numbers);
        if (unique.size() != REQUIRED_SIZE) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX + "당첨 번호는 중복될 수 없습니다.");
        }
    }

    private void validateBonus(int bonus, List<Integer> numbers) {
        if (bonus < LottoNumber.MIN_VALUE || bonus > LottoNumber.MAX_VALUE) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX + "보너스 번호는 1부터 45 사이여야 합니다.");
        }
        if (numbers.contains(bonus)) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX + "보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}


