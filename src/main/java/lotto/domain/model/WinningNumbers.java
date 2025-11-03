package lotto.domain.model;

import lotto.constants.ErrorMessages;
import lotto.constants.LottoConstants;

import java.util.List;

public class WinningNumbers {
    private final Lotto lotto;
    private final int bonus;

    private WinningNumbers(List<Integer> winningNumbers, int bonus) {
        this.lotto = new Lotto(winningNumbers);
        validateBonus(bonus, this.lotto);
        this.bonus = bonus;
    }

    public static WinningNumbers of(List<Integer> winningNumbers, int bonus) {
        return new WinningNumbers(winningNumbers, bonus);
    }

    private void validateBonus(int bonus, Lotto winning) {
        if (bonus < LottoConstants.MIN || bonus > LottoConstants.MAX) {
            throw new IllegalArgumentException(ErrorMessages.BONUS_RANGE_INVALID);
        }
        if (winning.getNumbers().contains(bonus)) {
            throw new IllegalArgumentException(ErrorMessages.BONUS_DUPLICATED);
        }
    }

    public Lotto getWinningLotto() {
        return lotto;
    }

    public int getBonus() {
        return bonus;
    }
}
