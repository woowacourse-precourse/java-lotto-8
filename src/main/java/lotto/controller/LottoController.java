package lotto.controller;

import lotto.domain.LottoManager;
import lotto.domain.WinningNumber;
import lotto.domain.WinningRecord;
import lotto.strategy.ConsoleStrategy;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;

    public LottoController() {
        this.inputView = new InputView(new ConsoleStrategy());
        this.outputView = new OutputView();
    }

    public void run() {
        long purchaseAmount = inputView.getPurchaseAmount();
        LottoManager lottoManager = new LottoManager(purchaseAmount);
        String purchasedLotto = lottoManager.toString();
        outputView.printPurchasedLotto(lottoManager.getLottoNum(), purchasedLotto);

        List<Integer> winningNumbers = inputView.getWinningNumbers();
        int bonusNumber = inputView.getBonusNumber();
        WinningNumber winningNumber = new WinningNumber(winningNumbers, bonusNumber);

        WinningRecord winningRecord = new WinningRecord(purchaseAmount);
        winningRecord.match(winningNumber, lottoManager);

        outputView.printWinningStatistics(winningRecord);
    }
}
