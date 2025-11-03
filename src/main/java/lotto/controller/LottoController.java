package lotto.controller;

import lotto.domain.PurchaseAmount;
import lotto.exception.LottoException;
import lotto.view.InputView;

public class LottoController {

    public LottoController() {
    }

    public void run() {
        PurchaseAmount purchaseAmount = getPurchaseAmount();
    }

    private PurchaseAmount getPurchaseAmount() {
        while(true) {
            try {
                String input = InputView.getPurchaseAmount();
                return new PurchaseAmount(input);
            } catch (LottoException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
