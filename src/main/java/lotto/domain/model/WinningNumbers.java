package lotto.domain.model;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

public final class WinningNumbers {
    private static final int REQUIRED_SIZE = 6;
    private static final int MIN = 1;
    private static final int MAX = 45;

    private static final String MSG_NULL = "당첨 번호 목록은 null일 수 없습니다.";
    private static final String MSG_SIZE = "당첨 번호는 정확히 6개여야 합니다.";
    private static final String MSG_RANGE = "당첨 번호는 1부터 45 사이여야 합니다.";
    private static final String MSG_DUPLICATE = "당첨 번호는 중복될 수 없습니다.";
    private static final String MSG_BONUS_RANGE = "보너스 번호는 1부터 45 사이여야 합니다.";
    private static final String MSG_BONUS_DUP = "보너스 번호는 당첨 번호와 중복될 수 없습니다.";

    private final List<Integer> numbers;
    private final int bonus;

    public WinningNumbers(List<Integer> numbers, int bonus) {
        requireNonNull(numbers);
        requireSize(numbers);
        this.numbers = toValidatedSortedImmutable(numbers);
        this.bonus = validateBonus(bonus, this.numbers);
    }

    public static WinningNumbers of(List<Integer> numbers, int bonus) {
        return new WinningNumbers(numbers, bonus);
    }

    private void requireNonNull(List<Integer> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException(MSG_NULL);
        }
    }

    private void requireSize(List<Integer> numbers) {
        if (numbers.size() != REQUIRED_SIZE) {
            throw new IllegalArgumentException(MSG_SIZE);
        }
    }

    private List<Integer> toValidatedSortedImmutable(List<Integer> source) {
        for (Integer n : source) {
            if (n == null || n < MIN || n > MAX) {
                throw new IllegalArgumentException(MSG_RANGE);
            }
        }
        TreeSet<Integer> sorted = new TreeSet<>(source);
        if (sorted.size() != source.size()) {
            throw new IllegalArgumentException(MSG_DUPLICATE);
        }
        return List.copyOf(new ArrayList<>(sorted));
    }

    private int validateBonus(int bonus, List<Integer> sortedWinning) {
        if (bonus < MIN || bonus > MAX) {
            throw new IllegalArgumentException(MSG_BONUS_RANGE);
        }
        if (sortedWinning.contains(bonus)) {
            throw new IllegalArgumentException(MSG_BONUS_DUP);
        }
        return bonus;
    }

    public List<Integer> numbersView() {
        return numbers; // List.copyOf로 이미 불변
    }

    public int bonus() {
        return bonus;
    }
}