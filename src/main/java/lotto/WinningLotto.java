package lotto;

import java.util.List;

public class WinningLotto {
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
      throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }
  }

  private void checkNumbersRange(Integer bonusNumber) {
    if (bonusNumber < 1 || bonusNumber > 45) {
      throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
    }
  }

}
