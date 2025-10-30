package lotto.controller;

import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;

    public LottoController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    public void run() {
        long purchaseAmount = inputView.getPurchaseAmount(inputView.readLine());
        List<Integer> winningNumbers = inputView.getWinningNumbers(inputView.readLine());
        int bonusNumber = inputView.getBonusNumber(inputView.readLine());


    }
}
