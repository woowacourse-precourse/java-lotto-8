package lotto.domain;

import java.util.*;

public final class WinningNumbers {
    private final Set<Integer> main;
    private final int bonus;

    public WinningNumbers(List<Integer> main, int bonus) {
        validateMain(main);
        validateBonus(main, bonus);
        this.main = new HashSet<>(main);
        this.bonus = bonus;
    }

    private void validateMain(List<Integer> nums) {
        if (nums == null || nums.size() != 6)
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        Set<Integer> set = new HashSet<>(nums);
        if (set.size() != 6)
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        for (Integer n : nums) {
            if (n == null || n < 1 || n > 45)
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 1부터 45 사이여야 합니다.");
        }
    }

    private void validateBonus(List<Integer> main, int bonus) {
        if (bonus < 1 || bonus > 45)
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이여야 합니다.");
        if (main.contains(bonus))
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }

    public boolean contains(int n) { return main.contains(n); }
    public int bonus() { return bonus; }
}