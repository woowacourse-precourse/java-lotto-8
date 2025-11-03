package lotto.domain;

import java.util.List;

public class WinningLotto {

  private final Lotto winningLotto;
  private final int bonusNumber;

  public WinningLotto(Lotto winningLotto, int bonusNumber) {
    this.winningLotto = winningLotto;
    validate(winningLotto.getNumbers(), bonusNumber);
    this.bonusNumber = bonusNumber;
  }

  private void validate(List<Integer> winningNumbers, int bonusNumber) {
    // 보너스 번호 범위 검증
    if (bonusNumber < 1 || bonusNumber > 45) {
      throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    // 당첨 번호와 보너스 번호 중복 검증
    if (winningNumbers.contains(bonusNumber)) {
      throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }
  }

  public Lotto getWinningLotto() {
    return winningLotto;
  }

  public int getBonusNumber() {
    return bonusNumber;
  }
}
