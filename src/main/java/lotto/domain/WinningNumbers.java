package lotto.domain;

import java.util.HashSet;
import java.util.Set;

public class WinningNumbers {

    private final Set<Integer> wins; // 6개 고유
    private final int bonus;

    public WinningNumbers(Set<Integer> wins, int bonus) {
        validate(wins, bonus);
        this.wins = wins;
        this.bonus = bonus;
    }

    private void validate(Set<Integer> wins, int bonus) {
        if (wins == null || wins.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
        if (wins.stream().anyMatch(n -> n < 1 || n > 45) || bonus < 1 || bonus > 45) {
            throw new IllegalArgumentException("[ERROR] 번호는 1~45 범위여야 합니다.");
        }
        if (new HashSet<>(wins).size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        }
        if (wins.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public int countMatch(Lotto lotto) {
        return (int) lotto.getNumbers().stream().filter(wins::contains).count();
    }

    public boolean isBonusMatched(Lotto lotto) {
        return lotto.getNumbers().contains(bonus);
    }
}