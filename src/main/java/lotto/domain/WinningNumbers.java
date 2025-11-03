package lotto.domain;

import java.util.List;

public class WinningNumbers {
    private final Lotto winningLotto;
    private final int bonus;

    public WinningNumbers(List<Integer> numbers, int bonus) {
        this.winningLotto = new Lotto(numbers);
        validateBonus(bonus);
        this.bonus = bonus;
    }

    private void validateBonus(int bonus) {
        if (bonus < 1 || bonus > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        if (winningLotto.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public boolean contains(int number) {
        return winningLotto.contains(number);
    }

    public int getBonus() {
        return bonus;
    }

    public Lotto getLotto() {
        return winningLotto;
    }
}