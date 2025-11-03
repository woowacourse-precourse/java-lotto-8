package lotto.domain;

import java.util.*;

public class WinningNumbers {

    // 상수
    private static final int REQUIRED_SIZE = 6;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    private final List<Integer> numbers; // 오름차순 불변 리스트
    private final int bonus;

    public WinningNumbers(List<Integer> numbers, int bonus) {
        validateNotNull(numbers);
        validateSize(numbers);
        validateRange(numbers);
        validateUnique(numbers);
        validateBonusRange(bonus);
        validateBonusNotDuplicated(numbers, bonus);

        this.numbers = toSortedUnmodifiable(numbers);
        this.bonus = bonus;
    }

    // --- 검증 ---
    private void validateNotNull(List<Integer> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호 목록이 null일 수 없다.");
        }
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != REQUIRED_SIZE) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 " + REQUIRED_SIZE + "개여야 한다.");
        }
    }

    private void validateRange(List<Integer> numbers) {
        for (Integer n : numbers) {
            if (n == null || n < MIN_NUMBER || n > MAX_NUMBER) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 " + MIN_NUMBER + "부터 " + MAX_NUMBER + " 사이여야 한다.");
            }
        }
    }

    private void validateUnique(List<Integer> numbers) {
        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없다.");
        }
    }

    private void validateBonusRange(int bonus) {
        if (bonus < MIN_NUMBER || bonus > MAX_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 " + MIN_NUMBER + "부터 " + MAX_NUMBER + " 사이여야 한다.");
        }
    }

    private void validateBonusNotDuplicated(List<Integer> numbers, int bonus) {
        if (numbers.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없다.");
        }
    }

    // --- 보관 ---
    private List<Integer> toSortedUnmodifiable(List<Integer> numbers) {
        List<Integer> copy = new ArrayList<>(numbers);
        Collections.sort(copy);
        return Collections.unmodifiableList(copy);
    }

    // --- 판정 보조 ---
    public int countMatches(Lotto lotto) {
        int count = 0;
        for (Integer n : lotto.getNumbers()) {
            if (numbers.contains(n)) {
                count++;
            }
        }
        return count;
    }

    public boolean isBonusMatched(Lotto lotto) {
        return lotto.getNumbers().contains(bonus);
    }

    // --- 조회 ---
    public List<Integer> getNumbers() {
        return numbers;
    }

    public int getBonus() {
        return bonus;
    }
}
