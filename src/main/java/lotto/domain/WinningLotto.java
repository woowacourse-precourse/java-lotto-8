package lotto.domain;

import static lotto.LottoError.DUPLICATED_NUMBER;
import static lotto.LottoError.OUT_OF_RANGE;
import static lotto.domain.LottoRule.MAX_NUMBER;
import static lotto.domain.LottoRule.MIN_NUMBER;

public class WinningLotto {
    private final WinningNumbers winningNumbers;
    private final int bonusNumber;

    private WinningLotto(WinningNumbers winningNumbers, int bonusNumber) {
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    public static WinningLotto of(WinningNumbers winningNumbers, int bonusNumber) {
        validate(winningNumbers, bonusNumber);
        return new WinningLotto(winningNumbers, bonusNumber);
    }

    public Rank match(Lotto lotto) {
        int matchCount = winningNumbers.countMatch(lotto);
        boolean matchBonus = lotto.contains(bonusNumber);
        return Rank.valueOf(matchCount, matchBonus);
    }


    private static void validate(WinningNumbers winningNumbers, int bonusNumber) {
        validateRange(bonusNumber);
        validateDuplication(winningNumbers, bonusNumber);
    }


    private static void validateDuplication(WinningNumbers winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(DUPLICATED_NUMBER.getMessage());
        }
    }

    private static void validateRange(int bonusNumber) {

        if (bonusNumber < MIN_NUMBER.getValue() || bonusNumber > MAX_NUMBER.getValue()) {
            throw new IllegalArgumentException(OUT_OF_RANGE.format(MIN_NUMBER.getValue(), MAX_NUMBER.getValue()));
        }
    }
}
