package lotto.domain.model;

import lotto.config.constants.ErrorMessage;
import lotto.config.constants.LottoConstants;

import java.util.List;

public class WinningLotto {

    private final Lotto winningLotto;
    private final int bonusNumber;

    public WinningLotto(List<Integer> winningNumbers, int bonusNumber) {
        this.winningLotto = new Lotto(winningNumbers);
        validateBonus(winningNumbers, bonusNumber);
        this.bonusNumber = bonusNumber;
    }

    private void validateBonus(List<Integer> winningNumbers, int bonusNumber) {
        validateBonusRange(bonusNumber);
        validateBonusDuplication(winningNumbers, bonusNumber);
    }

    private void validateBonusRange(int bonusNumber) {
        if (bonusNumber < LottoConstants.MIN_NUMBER || bonusNumber > LottoConstants.MAX_NUMBER) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.ERROR_LOTTO_NUMBER_RANGE);
        }
    }

    private void validateBonusDuplication(List<Integer> winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.ERROR_BONUS_DUPLICATE);
        }
    }

    public Rank determineRank(Lotto userLotto) {
        int matchCount = countMatch(userLotto);
        boolean matchBonus = userLotto.getNumbers().contains(this.bonusNumber);
        return Rank.valueOf(matchCount, matchBonus);
    }

    private int countMatch(Lotto userLotto) {
        List<Integer> userNumbers = userLotto.getNumbers();
        List<Integer> winningNumbers = winningLotto.getNumbers();

        int matchCount = LottoConstants.ZERO_INT;
        for (int winningNumber : winningNumbers) {
            if (userNumbers.contains(winningNumber)) {
                matchCount++;
            }
        }
        return matchCount;
    }
}
