package lotto.controller;

import java.util.List;
import java.util.Map;
import lotto.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.Money;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
  private final LottoMachine lottoMachine;

  public LottoController() {
    this.lottoMachine = new LottoMachine();
  }

  public void run() {
    Money money = inputPurchaseAmount();
    List<Lotto> lottos = generateLottos(money);

    OutputView.printPurchaseResult(lottos);

    WinningNumbers winningNumbers = inputWinningNumbers();
    Map<Rank, Integer> statistics = lottoMachine.calculateWinningStatistics(lottos, winningNumbers);
    double returnRate = lottoMachine.calculateReturnRate(statistics, money.getAmount());

    OutputView.printWinningStatistics(statistics);
    OutputView.printReturnRate(returnRate);
  }

  private Money inputPurchaseAmount() {
    while (true) {
      try {
        int amount = InputView.readPurchaseAmount();
        return new Money(amount);
      } catch (IllegalArgumentException e) {
        System.out.println(e.getMessage());
      }
    }
  }

  private List<Lotto> generateLottos(Money money) {
    int count = money.calculateLottoCount();
    return lottoMachine.generateLottos(count);
  }

  private WinningNumbers inputWinningNumbers() {
    List<Integer> winningNumbers = inputWinningNumbersList();
    int bonusNumber = inputBonusNumber(winningNumbers);
    return new WinningNumbers(winningNumbers, bonusNumber);
  }

  private List<Integer> inputWinningNumbersList() {
    while (true) {
      try {
        return InputView.readWinningNumbers();
      } catch (IllegalArgumentException e) {
        System.out.println(e.getMessage());
      }
    }
  }

  private int inputBonusNumber(List<Integer> winningNumbers) {
    while (true) {
      try {
        int bonusNumber = InputView.readBonusNumber();
        validateBonusNumber(bonusNumber, winningNumbers);
        return bonusNumber;
      } catch (IllegalArgumentException e) {
        System.out.println(e.getMessage());
      }
    }
  }

  private void validateBonusNumber(int bonusNumber, List<Integer> winningNumbers) {
    if (bonusNumber < 1 || bonusNumber > 45) {
      throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
    }
    if (winningNumbers.contains(bonusNumber)) {
      throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }
  }

  // 테스트용 메서드 (package-private)
  void validateBonusNumberForTest(int bonusNumber, List<Integer> winningNumbers) {
    validateBonusNumber(bonusNumber, winningNumbers);
  }
}