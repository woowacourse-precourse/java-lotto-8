package lotto.domain.entity;

import java.util.List;
import lotto.exception.ErrorMessage;

public class WinningNumbers {

    private static final int MIN = 1;
    private static final int MAX = 45;

    private final Lotto main;
    private final int bonus;

    public WinningNumbers(Lotto main, int bonus) {
        validate(main, bonus);
        this.main = main;
        this.bonus = bonus;
    }

    private void validate(Lotto main, int bonus) {
        bonusNotDuplicated(main, bonus);
        hasOutOfRange(bonus);
    }

    private void bonusNotDuplicated(Lotto main, int bonus) {
        if (main.getNumbers().contains(bonus)) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_DUPLICATED.toString());
        }
    }

    private void hasOutOfRange(int bonus) {
        if (bonus < MIN || MAX < bonus) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_OUT_OF_RANGE.toString());
        }
    }

    public int getBonus() {
        return bonus;
    }

    public List<Integer> getMainNumbers() {
        return main.getNumbers();
    }
}