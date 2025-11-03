package lotto.domain;

import lotto.Lotto;

public class WinningLotto {
    private static final String ERROR_PREFIX = "[ERROR] ";
    public static final String ERROR_DUPLICATE_BONUS = ERROR_PREFIX + "보너스 번호는 당첨 번호와 중복될 수 없습니다.";
    public static final String ERROR_INVALID_BONUS_RANGE =
            ERROR_PREFIX + "보너스 번호는 " + Lotto.MIN_LOTTO_NUMBER + "부터 " + Lotto.MAX_LOTTO_NUMBER + " 사이의 숫자여야 합니다.";

    private final Lotto winningNumbers;
    private final int bonusNumber;

    public WinningLotto(Lotto winningNumbers, int bonusNumber) {
        validateBonusNumber(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    private void validateBonusNumber(Lotto winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(ERROR_DUPLICATE_BONUS);
        }
        if (bonusNumber < Lotto.MIN_LOTTO_NUMBER || bonusNumber > Lotto.MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException(ERROR_INVALID_BONUS_RANGE);
        }
    }

    public Rank calculateRank(Lotto userLotto) {
        int matchCount = userLotto.countMatchingNumbers(winningNumbers);
        boolean hasBonus = userLotto.contains(bonusNumber);
        return Rank.valueOf(matchCount, hasBonus);
    }
}