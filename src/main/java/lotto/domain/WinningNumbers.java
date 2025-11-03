package lotto.domain;

import lotto.common.ErrorMessage;

public class WinningNumbers {
    private final Lotto mainNumbers; // Lotto 생성자에서 검증
    private final int bonusNumber;

    public WinningNumbers(Lotto mainNumbers, int bonusNumber) {
        this.mainNumbers = mainNumbers;
        validateBonusNumber(bonusNumber);
        this.bonusNumber = bonusNumber;
    }

    private void validateBonusNumber(int bonusNumber) {
        validateRange(bonusNumber);
        validateDuplicate(bonusNumber);
    }

    private void validateRange(int bonusNumber) {
        if (bonusNumber < LottoConstants.MIN_LOTTO_NUMBER || bonusNumber > LottoConstants.MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOTTO_RANGE.getMessage());
        }
    }

    private void validateDuplicate(int bonusNumber) {
        if (mainNumbers.containsNumber(bonusNumber)) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATED_BONUS_NUMBER.getMessage());
        }
    }

    public Rank compare(Lotto userLotto) {
        int matchCount = countMatchedMainNumbers(userLotto);
        boolean matchesBonus = isBonusNumberMatched(userLotto);
        return Rank.rank(matchCount, matchesBonus);
    }

    private int countMatchedMainNumbers(Lotto userLotto) {
        return userLotto.countMatches(mainNumbers);
    }

    private boolean isBonusNumberMatched(Lotto userLotto) {
        return userLotto.containsNumber(bonusNumber);
    }
}
