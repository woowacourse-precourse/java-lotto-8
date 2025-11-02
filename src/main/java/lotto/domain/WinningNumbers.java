package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WinningNumbers {
    private static final int size = 6;
    private static final int min = 1;
    private static final int max = 45;

    private List<Integer> main;
    private int bonus;

    public WinningNumbers(List<Integer> main, int bonus) {
        validateMain(main);
        validateBonus(bonus, main);
        this.main = main;
        this.bonus = bonus;
    }

    private void validateMain(List<Integer> main) {
        requireSize(main);
        requireNoDuplicate(main);
        checkRange(main);
    }

    private void validateBonus(int bonus, List<Integer> main) {
        requireRange(bonus);
        requireNotOverlapWithMain(bonus, main);
    }

    private void requireSize(List<Integer> main) {
        if (main == null || main.size() != size) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
    }

    private void requireNoDuplicate(List<Integer> main) {
        Set<Integer> set = new HashSet<>(main);
        if (set.size() != size) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호에 중복이 있습니다.");
        }
    }

    private void checkRange(List<Integer> main) {
        for (int n : main) {
            requireRange(n);
        }
    }

    private void requireRange(int n) throws IllegalArgumentException {
        if (n < min || n > max) {
            throw new IllegalArgumentException("[ERROR] 번호는 1부터 45 사이여야 합니다.");
        }
    }

    private void requireNotOverlapWithMain(int bonus, List<Integer> main) {
        if (main.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public List<Integer> main() {
        return main;
    }

    public int bonus() {
        return bonus;
    }
}
