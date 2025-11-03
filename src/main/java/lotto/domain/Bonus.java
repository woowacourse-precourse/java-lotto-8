package lotto.domain;

import lotto.util.InputChecker;

import static lotto.message.ExceptionMessage.BONUS_DUP_WINNING_EXCEPTION_MESSAGE;
import static lotto.message.ExceptionMessage.BONUS_NUMBER_EXCEPTION_MESSAGE;

public class Bonus {
    private int bonusNumber;

    public Bonus(String bonusInput, WinningLotto winningLotto) {
        validate(bonusInput, winningLotto);
        this.bonusNumber = Integer.parseInt(bonusInput);
    }

    private void validate(String bonusInput, WinningLotto winningLotto) {
        try {
            InputChecker.isEmpty(bonusInput);
            int bonus = Integer.parseInt(bonusInput);
            if (bonus < 1 || bonus > 45) {
                throw new IllegalArgumentException(BONUS_NUMBER_EXCEPTION_MESSAGE.getMessage());
            } else if (winningLotto.isContain(bonus)) {
                throw new IllegalArgumentException(BONUS_DUP_WINNING_EXCEPTION_MESSAGE.getMessage());
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(BONUS_NUMBER_EXCEPTION_MESSAGE.getMessage());
        }
    }

    public int getNumber() {
        return bonusNumber;
    }
}
