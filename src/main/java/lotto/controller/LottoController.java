package lotto.controller;

import lotto.domain.LottosManager;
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
        LottosManager lottosManager = new LottosManager(purchaseAmount);
        String purchasedLotto = lottosManager.toString();
        outputView.printPurchasedLotto(lottosManager.getLottoNum(), purchasedLotto);

        List<Integer> winningNumbers = inputView.getWinningNumbers();
        int bonusNumber = inputView.getBonusNumber();
        WinningNumber winningNumber = new WinningNumber(winningNumbers, bonusNumber);

        WinningRecord winningRecord = new WinningRecord(purchaseAmount);
        winningRecord.match(winningNumber, lottosManager);

        outputView.printWinningStatistics(winningRecord);
    }
}
