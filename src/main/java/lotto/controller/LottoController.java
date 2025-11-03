package lotto.controller;

import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.WinningLotto;
import lotto.service.LottoService;
import lotto.service.WinningService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

  private InputView inputView;
  private OutputView outputView;
  private LottoService lottoService;
  private WinningService winningService;

  public LottoController() {
    this.inputView = new InputView();
    this.outputView = new OutputView();
    this.lottoService = new LottoService();
    this.winningService = new WinningService();
  }

  // 로또 게임 실행 메서드
  public void run() {
    int purchaseAmount = readPurchaseAmount();
    List<Lotto> buyLottos = lottoService.buyLotto(purchaseAmount);
    outputView.printLottos(buyLottos);

    WinningLotto winningLotto = readWinningLotto();

    Map<LottoRank, Integer> countWinningPerRank = winningService.countWinningPerRank(buyLottos,
        winningLotto);
    outputView.printWinningStatistics(countWinningPerRank);

    double totalProfit = winningService.calculateProfit(countWinningPerRank, purchaseAmount);
    outputView.printProfit(totalProfit);
  }

  // 입력 관련 메서드들
  private int readPurchaseAmount() {
    try {
      return inputView.inputPurchaseAmount();
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
      return readPurchaseAmount();
    }
  }

  private List<Integer> readWinningNumbers() {
    try {
      return inputView.inputWinningNumbers();
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
      return readWinningNumbers();
    }
  }

  private int readBonusNumber() {
    try {
      return inputView.inputBonusNumber();
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
      return readBonusNumber();
    }
  }

  private WinningLotto readWinningLotto() {
    Lotto winningLotto = readValidWinningLotto();
    int bonusNumber = readValidBonusNumber(winningLotto);
    return new WinningLotto(winningLotto, bonusNumber);
  }

  private Lotto readValidWinningLotto() {
    try {
      List<Integer> winningNumbers = readWinningNumbers();
      return new Lotto(winningNumbers);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
      return readValidWinningLotto();
    }
  }

  private int readValidBonusNumber(Lotto winningLotto) {
    try {
      int bonusNumber = readBonusNumber();
      new WinningLotto(winningLotto, bonusNumber); // 검증 목적
      return bonusNumber;
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
      return readValidBonusNumber(winningLotto);
    }
  }
}
