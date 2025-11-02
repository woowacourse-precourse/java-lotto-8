package lotto.controller;

import lotto.domain.*;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoGame {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    public LottoGame() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoMachine = new LottoMachine();
    }

    public void run() {
        PurchaseAmount purchaseAmount = inputView.getPurchaseAmount();

        Lottos userLottos = lottoMachine.buyLottos(purchaseAmount);
        outputView.printLottoCount(userLottos);
        outputView.printLottos(userLottos);

        WinningLotto winningLotto = getWinningLottoWithBonus();

        Statistics statistics = new Statistics(userLottos, winningLotto);
        outputView.printStatistics(statistics);
        outputView.printProfitRate(statistics, purchaseAmount);
    }

    private WinningLotto getWinningLottoWithBonus() {

        List<Integer> winningNumbers = inputView.getWinningNumbers();

        while (true) {
            try {
                int bonusNumber = inputView.getBonusNumber();

                return new WinningLotto(winningNumbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                outputView.printError(e);
            }
        }
    }
}
