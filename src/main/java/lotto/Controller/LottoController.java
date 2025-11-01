package lotto.Controller;

import lotto.View.InputView;
import lotto.View.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(InputView inputview, OutputView outputview) {
        this.inputView = inputview;
        this.outputView = outputview;
    }

    public void run() {
        int purchaseAmount = getPurchaseAmount();
    }

    private int getPurchaseAmount() {
        outputView.requestPurchaseAmount();
        String amount = inputView.inputPurchaseAmount();
        return Integer.parseInt(amount);
    }

}
