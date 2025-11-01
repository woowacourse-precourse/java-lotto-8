package lotto.controller;

import lotto.domain.PurchaseAmount;
import lotto.domain.PurchasedLottos;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(InputView inputview, OutputView outputview) {
        this.inputView = inputview;
        this.outputView = outputview;
    }

    public void run() {
        PurchaseAmount purchaseAmount = getPurchaseAmount();
        PurchasedLottos purchasedLottos = purchaseLottos(purchaseAmount);
    }

    private PurchaseAmount getPurchaseAmount() {
        while (true) {
            try {
                outputView.requestPurchaseAmount();
                String amount = inputView.inputPurchaseAmount();
                return new PurchaseAmount(amount);
            } catch (IllegalArgumentException e) {
                outputView.printError(e);
            }
        }
    }

    private PurchasedLottos purchaseLottos(PurchaseAmount purchaseAmount) {
        return new PurchasedLottos(purchaseAmount);
    }

}
