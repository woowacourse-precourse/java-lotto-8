package lotto;

import java.util.List;

import lotto.constants.ErrorMessages;

public class WinningLotto {
  private static final int MIN_LOTTO_NUMBER = 1;
  private static final int MAX_LOTTO_NUMBER = 45;

  private final Integer bonusNumber;
  private final Lotto winningNumbersOnlyLotto;

  public WinningLotto(Lotto lotto, Integer bonusNumber) {
    validateBonusNumber(lotto, bonusNumber);
    this.winningNumbersOnlyLotto = lotto;
    this.bonusNumber = bonusNumber;
  }

  public LottoMatchResult calculateMatchCount(Lotto targetLotto) {
    List<Integer> winningNumbers = winningNumbersOnlyLotto.getNumbers();
    List<Integer> lottoNumbers = targetLotto.getNumbers();

    int matchCount = (int) lottoNumbers
        .stream()
        .filter(winningNumbers::contains)
        .count();
    boolean isBonusMatch = lottoNumbers.contains(bonusNumber);

    return new LottoMatchResult(matchCount, isBonusMatch);
  }

  private void validateBonusNumber(Lotto lotto, Integer bonusNumber) {
    checkNumbersDuplicate(lotto.getNumbers(), bonusNumber);
    checkNumbersRange(bonusNumber);
  }

  private void checkNumbersDuplicate(List<Integer> numbers, Integer bonusNumber) {
    if (numbers.contains(bonusNumber)) {
      throw new IllegalArgumentException(ErrorMessages.DUPLICATE_BONUS_NUMBER);
    }
  }

  private void checkNumbersRange(Integer bonusNumber) {
    if (bonusNumber < MIN_LOTTO_NUMBER || bonusNumber > MAX_LOTTO_NUMBER) {
      throw new IllegalArgumentException(ErrorMessages.INVALID_BONUS_NUMBER_RANGE);
    }
  }

}
