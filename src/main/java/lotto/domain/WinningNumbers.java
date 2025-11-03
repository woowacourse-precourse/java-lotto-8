package lotto.domain;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class WinningNumbers {
    private final Set<Integer> mainNumbers;
    private final Integer bonus;

    private WinningNumbers(Set<Integer> mainNumbers, Integer bonus) {
        if (mainNumbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복 없이 6개여야 합니다.");
        }
        for (Integer n : mainNumbers) {
            if (n == null || n < 1 || n > 45) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 1부터 45 사이의 정수여야 합니다.");
            }
        }

        if (bonus != null) {
            if (bonus < 1 || bonus > 45) {
                throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 정수여야 합니다.");
            }
            if (mainNumbers.contains(bonus)) {
                throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
            }
        }

        this.mainNumbers = Collections.unmodifiableSet(new HashSet<>(mainNumbers));
        this.bonus = bonus;
    }

    public static WinningNumbers of(Set<Integer> mainNumbers) {
        return new WinningNumbers(mainNumbers, null);
    }

    public WinningNumbers withBonus(int bonus) {
        return new WinningNumbers(this.mainNumbers, bonus);
    }

    public Set<Integer> mainNumbers() {
        return mainNumbers;
    }

    public int bonus() {
        return bonus;
    }
}
