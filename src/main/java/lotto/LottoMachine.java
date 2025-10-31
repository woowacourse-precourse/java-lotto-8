package lotto;

public class LottoMachine {
  private final Integer money;

  public LottoMachine(Integer money) {
    validateMoney(money);
    this.money = money;
  }

  private void validateMoney(Integer money) {
    if (money < 1000 || money > 20000) {
      throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 1,000원 이상 20,000원 이하여야 합니다.");
    }
  }

}
