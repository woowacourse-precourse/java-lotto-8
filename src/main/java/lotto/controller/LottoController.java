package lotto.controller;

import lotto.Util.LottoGenerator;
import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;
import lotto.exception.LottoException;
import lotto.view.InputView;

public class LottoController {

    public LottoController() {
    }

    public void run() {
        PurchaseAmount purchaseAmount = getPurchaseAmount();
        Lottos lottos = LottoGenerator.generate(purchaseAmount);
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
