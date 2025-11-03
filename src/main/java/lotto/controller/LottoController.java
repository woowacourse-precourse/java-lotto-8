package lotto.controller;

import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {
    public void run() {
        int purchaseAmount = InputView.readPurchaseAmount();
        List<Integer> winningNumbers = InputView.readWinningNumbers();
        int bonusNumber = InputView.readBonusNumber(winningNumbers);

        OutputView.printPurchaseAmount(purchaseAmount);
        OutputView.printWinningNumbers(winningNumbers);
        OutputView.printBonusNumber(bonusNumber);
    }
}
