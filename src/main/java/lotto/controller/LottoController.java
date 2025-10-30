package lotto.controller;

import lotto.domain.Lottos;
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
        Lottos lottos = new Lottos(purchaseAmount);
        String purchasedLotto = lottos.toString();
        outputView.printPurchasedLotto(lottos.getLottoNum(), purchasedLotto);

        List<Integer> winningNumbers = inputView.getWinningNumbers();
        int bonusNumber = inputView.getBonusNumber();


    }
}
