package lotto.domain;

import lotto.Lotto;

import java.util.HashSet;
import java.util.List;

public class WinningNumbers {
    private final Lotto main;
    private final int bonus;

    public WinningNumbers(List<Integer> mainNumbers, int bonus) {
        this.main = new Lotto(mainNumbers);
        ensureBonusNotDuplicated(mainNumbers, bonus);
        this.bonus = bonus;
    }

    private void ensureBonusNotDuplicated(List<Integer> mainNumbers, int bonus) {
        if (new HashSet<>(mainNumbers).contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 중복될 수 없습니다.");
        }
    }


}
