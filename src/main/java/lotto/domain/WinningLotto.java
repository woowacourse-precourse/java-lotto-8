package lotto.domain;

import lotto.config.LottoConfig;
import lotto.exception.ErrorMessage;

public class WinningLotto {
    private static final int MIN_NUMBER = LottoConfig.MIN_NUMBER.getValue();
    private static final int MAX_NUMBER = LottoConfig.MAX_NUMBER.getValue();

    private final Lotto winningLotto;
    private final int bonusNumber;

    public WinningLotto(Lotto winningLotto, int bonusNumber) {
        validate(winningLotto, bonusNumber);
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    private void validate(Lotto winningLotto, int bonusNumber) {
        validateBonusNumberRange(bonusNumber);
        validateBonusNumberDuplication(winningLotto, bonusNumber);
    }

    private void validateBonusNumberRange(int bonusNumber) {
        if (bonusNumber < MIN_NUMBER || bonusNumber > MAX_NUMBER) {
            throw new IllegalArgumentException(
                    ErrorMessage.INVALID_LOTTO_NUMBER_RANGE.getMessage(bonusNumber, MIN_NUMBER, MAX_NUMBER)
            );
        }
    }

    private void validateBonusNumberDuplication(Lotto winningLotto, int bonusNumber) {
        if (winningLotto.getLotto().contains(bonusNumber)) {
            throw new IllegalArgumentException(
                    ErrorMessage.DUPLICATE_BONUS_NUMBER.getMessage()
            );
        }
    }

    public Rank match(Lotto userLotto) {
        long matchCount = userLotto.getLotto().stream()
                .filter(winningLotto.getLotto()::contains)
                .count();

        boolean matchBonus = userLotto.getLotto().contains(bonusNumber);

        return Rank.valueOf(matchCount, matchBonus);
    }
}
