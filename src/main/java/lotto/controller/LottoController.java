package lotto.controller;

import lotto.Util.LottoGenerator;
import lotto.domain.*;
import lotto.domain.lotto.Lottos;
import lotto.domain.winning.BonusNumber;
import lotto.domain.winning.WinningLotto;
import lotto.domain.winning.WinningNumbers;
import lotto.exception.LottoException;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    public LottoController() {
    }

    public void run() {
        PurchaseAmount purchaseAmount = getPurchaseAmount();
        Lottos lottos = LottoGenerator.generate(purchaseAmount);

        WinningNumbers winningNumbers = getWinningNumbers();
        LottoResult lottoResult = new LottoResult(lottos, winningNumbers);
        OutputView.printResult(lottoResult);

        double rateOfReturn = lottoResult.calculateRateOfReturn(purchaseAmount);
        OutputView.printRateOfReturn(rateOfReturn);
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

    private WinningNumbers getWinningNumbers() {
        while(true) {
            try {
                WinningLotto winningLotto = getWinningLotto();
                BonusNumber bonusNumber = getBonusNumber();
                return new WinningNumbers(winningLotto, bonusNumber);
            } catch (LottoException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private WinningLotto getWinningLotto() {
        String input = InputView.getWinningLotto();
        return new WinningLotto(input);
    }


    private BonusNumber getBonusNumber() {
        String input = InputView.getBonusNumber();
        return new BonusNumber(input);
    }
}
