package lotto;

import java.util.List;

import camp.nextstep.edu.missionutils.Randoms;

public class LottoMachine {
  private final Integer money;

  public LottoMachine(Integer money) {
    validateMoney(money);
    this.money = money;
  }

  private Lotto generateLotto() {
    List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);

    return new Lotto(numbers);
  }

  private void validateMoney(Integer money) {
    if (money < 1000 || money > 20000) {
      throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 1,000원 이상 20,000원 이하여야 합니다.");
    }
  }

}
