package lotto.domain;

public class Money {
  private static final int LOTTO_PRICE = 1000;
  private static final int MINIMUM_AMOUNT = 1;

  private final int amount;

  public Money(int amount) {
    validate(amount);
    this.amount = amount;
  }

  private void validate(int amount) {
    validatePositiveAmount(amount);
    validateThousandUnit(amount);
  }

  private void validatePositiveAmount(int amount) {
    if (amount < MINIMUM_AMOUNT) {
      throw new IllegalArgumentException("[ERROR] 구입 금액은 0원보다 커야 합니다.");
    }
  }

  private void validateThousandUnit(int amount) {
    if (amount % LOTTO_PRICE != 0) {
      throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
    }
  }

  public int calculateLottoCount() {
    return amount / LOTTO_PRICE;
  }

  public int getAmount() {
    return amount;
  }
}