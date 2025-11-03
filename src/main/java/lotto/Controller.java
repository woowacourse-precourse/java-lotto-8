package lotto;

import java.util.Arrays;
import java.util.List;

import lotto.constants.ErrorMessages;

public class Controller {

  private final InputView inputView;
  private final OutputView outputView;

  private Lotto winningNumbersOnlyLotto;
  private Integer purchaseAmount;
  private List<Lotto> lottos;
  private WinningLotto winningLotto;

  public Controller(InputView inputView, OutputView outputView) {
    this.inputView = inputView;
    this.outputView = outputView;
  }

  public void readPurchaseAmount() {
    outputView.printPurchaseAmountRequestMessage();
    String input = inputView.readMoney();

    purchaseAmount = parseInteger(input);
  }

  public void purchaseLottos() {
    LottoMachine lottoMachine = new LottoMachine(purchaseAmount);
    lottos = lottoMachine.purchase();

    printPurchasedLottos(lottos);
  }

  public void readWinningNumbersOnlyLotto() {
    outputView.printWinningNumbersRequestMessage();
    String numbersInput = inputView.readWinningNumbers();

    List<Integer> numbers = parseNumbers(numbersInput);
    winningNumbersOnlyLotto = new Lotto(numbers);
  }

  public void readBonusNumber() {
    outputView.printBonusNumberRequestMessage();
    String input = inputView.readBonusNumber();

    winningLotto = createWinningLotto(input);
  }

  public WinningStatistics aggregateStatistics() {
    WinningStatistics statistics = new WinningStatistics(purchaseAmount);
    for (Lotto lotto : lottos) {
      Rank rank = Rank.valueOf(winningLotto.calculateMatchCount(lotto));
      statistics.add(rank);
    }

    return statistics;
  }

  public void printPurchasedLottos(List<Lotto> lottos) {
    outputView.printPurchasedLottos(lottos);
  }

  public void printStatistics(WinningStatistics statistics) {
    outputView.printStatistics(statistics);
  }

  public void printErrorMessage(String message) {
    outputView.printErrorMessage(message);
  }

  private WinningLotto createWinningLotto(String bonusNumberInput) {
    int bonusNumber = parseInteger(bonusNumberInput);

    return new WinningLotto(winningNumbersOnlyLotto, bonusNumber);
  }

  private List<Integer> parseNumbers(String input) {
    return Arrays.stream(input.split(","))
        .map(String::trim)
        .map(this::parseInteger)
        .toList();
  }

  private Integer parseInteger(String input) {
    try {
      return Integer.parseInt(input.trim());
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException(ErrorMessages.INVALID_NUMBER, e);
    }
  }

}