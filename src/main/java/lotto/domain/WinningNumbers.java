package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WinningNumbers {

    private static final int SIZE = 6;
    private static final int MIN = 1;
    private static final int MAX = 45;

    private final Set<Integer> mains;
    private final int bonus;

    public WinningNumbers(List<Integer> mains, int bonus) {
        validateMains(mains);
        validateBonus(bonus, mains);
        this.mains = Set.copyOf(mains);
        this.bonus = bonus;
    }

    private void validateMains(List<Integer> mains) {
        if (mains.size() != SIZE) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
        for (int n : mains) {
            if (n < MIN || n > MAX) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 1~45 범위여야 합니다.");
            }
        }
        if (new HashSet<>(mains).size() != mains.size()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        }
    }

    private void validateBonus(int bonus, List<Integer> mains) {
        if (bonus < MIN || bonus > MAX) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1~45 범위여야 합니다.");
        }
        if (mains.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public int countMatches(Lotto lotto) {
        int c = 0;
        for (int n : lotto.numbers()) if (mains.contains(n)) c++;
        return c;
    }

    public boolean bonusMatched(Lotto lotto) {
        return lotto.numbers().contains(bonus);
    }
}
