package lotto;

import lotto.domain.Money;
import lotto.domain.PurchaseAmount;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();

    public void run() {
        outputView.printPurchaseAmountRequest();
        Money amount = Money.from(inputView.readInput());
        PurchaseAmount purchaseAmount = PurchaseAmount.from(amount);
    }
}
