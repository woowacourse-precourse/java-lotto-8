package lotto.controller;

import static lotto.io.InputView.closeConsole;
import static lotto.io.InputView.getBonusNumber;
import static lotto.io.InputView.getPurchaseAmount;
import static lotto.io.InputView.getWinningNumbers;
import static lotto.io.OutputView.showPurchaseResult;
import static lotto.io.OutputView.showWinningStatistics;

import java.util.List;
import lotto.domain.lotto.LottoOrder;
import lotto.domain.numberpicker.RandomNumberPicker;
import lotto.domain.winning.WinningResult;

public class LottoController {

    private LottoController() {
    }

    public static void run() {
        Integer purchaseAmount = getPurchaseAmount();

        LottoOrder lottoOrder = new LottoOrder(purchaseAmount, new RandomNumberPicker());
        showPurchaseResult(lottoOrder);

        List<Integer> winningNumbers = getWinningNumbers();
        Integer bonusNumber = getBonusNumber();

        WinningResult winningResult = lottoOrder.getWinningResult(winningNumbers, bonusNumber);

        showWinningStatistics(winningResult);
        closeConsole();
    }
}
