package lotto;

import lotto.domain.PurchaseAmount;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();

    public void run() {
        outputView.printPurchaseAmountRequest();
        PurchaseAmount purchaseAmount = PurchaseAmount.from(inputView.readInput());
    }
}
