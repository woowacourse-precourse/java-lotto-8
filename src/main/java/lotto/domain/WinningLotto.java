package lotto.domain;

import lotto.validation.InputValidator;

public class WinningLotto {

    private final Lotto winningNumbers;
    private final int bonusNumber;

    public WinningLotto(Lotto winningNumbers, int bonusNumber) {
        validate(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    private void validate(Lotto winningLotto, int bonus) {
        InputValidator.validateNumberRange(bonus);
        if (winningLotto.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호가 당첨 번호와 중복됩니다.");
        }
    }

    public Prize check(Lotto userLotto) {
        int matchCount = userLotto.countMatches(winningNumbers);
        boolean hasBonus = userLotto.contains(bonusNumber);
        return Prize.valueOf(matchCount, hasBonus);
    }
}
