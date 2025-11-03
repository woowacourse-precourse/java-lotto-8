package lotto.controller;

import lotto.Util.LottoGenerator;
import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;
import lotto.domain.WinningLotto;
import lotto.exception.LottoException;
import lotto.view.InputView;

public class LottoController {

    public LottoController() {
    }

    public void run() {
        PurchaseAmount purchaseAmount = getPurchaseAmount();
        Lottos lottos = LottoGenerator.generate(purchaseAmount);

        WinningLotto winningLotto = getWinningLotto();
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

    private WinningLotto getWinningLotto() {
        while(true) {
            try {
                String input = InputView.getWinningLotto();
                return new WinningLotto(input);
            } catch (LottoException e) {
                System.out.println(e.getMessage());
            }
        }
    }

}
