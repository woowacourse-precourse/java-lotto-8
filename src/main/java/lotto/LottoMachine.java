package lotto;

import java.util.List;
import java.util.stream.Stream;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.constants.ErrorMessages;

public class LottoMachine {
  public static final int LOTTO_PRICE = 1000;
  private static final int MIN_PURCHASE_AMOUNT = 1000;
  private static final int MAX_PURCHASE_AMOUNT = 20000;
  private static final int MIN_LOTTO_NUMBER = 1;
  private static final int MAX_LOTTO_NUMBER = 45;

  private final Integer money;

  public LottoMachine(Integer money) {
    validateMoney(money);
    this.money = money;
  }

  public List<Lotto> purchase() {
    Integer generateCount = calculateGenerateCount();

    return Stream.generate(this::generateLotto)
        .limit(generateCount)
        .toList();
  }

  private Lotto generateLotto() {
    List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
        MIN_LOTTO_NUMBER, MAX_LOTTO_NUMBER, Lotto.LOTTO_NUMBER_SIZE);

    return new Lotto(numbers);
  }

  private Integer calculateGenerateCount() {
    return money / LOTTO_PRICE;
  }

  private void validateMoney(Integer money) {
    if (money < MIN_PURCHASE_AMOUNT || money > MAX_PURCHASE_AMOUNT) {
      throw new IllegalArgumentException(ErrorMessages.INVALID_PURCHASE_AMOUNT_RANGE);
    }
  }

}
