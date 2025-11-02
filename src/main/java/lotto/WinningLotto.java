package lotto;

import java.util.List;

public class WinningLotto extends Lotto {
  private final Integer bonusNumber;

  public WinningLotto(List<Integer> numbers, Integer bonusNumber) {
    super(numbers);
    validateBonusNumber(numbers, bonusNumber);
    this.bonusNumber = bonusNumber;
  }

  public LottoMatchResult calculateMatchCount(Lotto lotto) {
    List<Integer> winningNumbers = super.getNumbers();
    List<Integer> lottoNumbers = lotto.getNumbers();

    int matchCount = (int) lottoNumbers
        .stream()
        .filter(winningNumbers::contains)
        .count();
    boolean isBonusMatch = lottoNumbers.contains(bonusNumber);

    return new LottoMatchResult(matchCount, isBonusMatch);
  }

  private void validateBonusNumber(List<Integer> numbers, Integer bonusNumber) {
    checkNumbersDuplicate(numbers, bonusNumber);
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
