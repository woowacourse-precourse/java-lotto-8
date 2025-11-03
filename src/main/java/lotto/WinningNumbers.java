package lotto;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WinningNumbers {
    private final Set<Integer> main; // 당첨 6개
    private final int bonus;         // 보너스 1개

    public WinningNumbers(Set<Integer> main, int bonus) {
        validate(main, bonus);
        this.main = Set.copyOf(main);
        this.bonus = bonus;
    }

    private void validate(Set<Integer> main, int bonus) {
        if (main == null || main.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 정확히 6개여야 합니다.");
        }
        if (!isInRange(main)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이여야 합니다.");
        }
        if (bonus < 1 || bonus > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이여야 합니다.");
        }
        if (main.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    private boolean isInRange(Set<Integer> nums) {
        for (int n : nums) if (n < 1 || n > 45) return false;
        return true;
    }

    /** 로또 한 장과의 일치 개수 계산 */
    public int matchedCount(Lotto lotto) {
        int count = 0;
        for (int n : lotto.numbers()) {
            if (main.contains(n)) count++;
        }
        return count;
    }

    /** 로또 한 장이 보너스 번호를 포함하는지 */
    public boolean isBonusHit(Lotto lotto) {
        return lotto.numbers().contains(bonus);
    }

    public Set<Integer> main() { return main; }
    public int bonus() { return bonus; }
}
