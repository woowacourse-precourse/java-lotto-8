package lotto.presentation;

import lotto.domain.dto.PurchaseAmountDto;
import lotto.io.InputReader;
import lotto.io.OutputWriter;
import lotto.util.LottoConstant;

public class LottoController {

    private final InputReader inputReader;
    private final OutputWriter outputWriter;

    public LottoController() {
        this.inputReader = new InputReader();
        this.outputWriter = new OutputWriter();
    }

    public void run() {
        outputWriter.printMessage(LottoConstant.MESSAGE_ENTER_PURCHASE_AMOUNT);

        PurchaseAmountDto purchaseAmount = getPurchaseAmount();

        displayPurchasedLottoCount(purchaseAmount.getCount());

    }

    private PurchaseAmountDto getPurchaseAmount() {
        try {
            return inputReader.readPurchaseAmount();
        } catch (IllegalArgumentException e) {
            outputWriter.printMessage(e.getMessage());
            return getPurchaseAmount();
        }
    }

    private void displayPurchasedLottoCount(int count) {
        outputWriter.printMessage(LottoConstant.MESSAGE_PURCHASE_RESULT, count);
    }

}
