// lotto/domain/WinningNumbers.java
package lotto.domain;
import lotto.Lotto;

import java.util.List;

public class WinningNumbers {
    private final Lotto lotto;
    private final int bonus;

    public WinningNumbers(List<Integer> numbers, int bonus) {
        this.lotto = new Lotto(numbers);
        validateBonus(bonus);
        this.bonus = bonus;
    }
    private void validateBonus(int b) {
        if (b < 1 || b > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        if (lotto.getNumbers().contains(b)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
    public Lotto lotto() { return lotto; }
    public int bonus() { return bonus; }
}
