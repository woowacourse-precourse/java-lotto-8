package lotto;

public class LottoController {
    private final InputView inputView;
    private final Parser parser;

    public LottoController(InputView inputView, Parser parser) {
        this.inputView = inputView;
        this.parser = parser;
    }

    public void run() {
        String amountInput = inputView.readPurchaseAmount();
        PurchaseAmount purchaseAmount = new PurchaseAmount(parser.parseAmount(amountInput));
    }
}
