package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.PurchaseAmount;
import lotto.domain.PurchasedLottos;
import lotto.domain.WinningLotto;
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
        PurchasedLottos purchasedLottos = getPurchasedLottos(purchaseAmount);
        showPurchasedLottos(purchasedLottos);
        WinningLotto winningLotto = getWinningLotto();
        calculateLottoResult(purchaseAmount, purchasedLottos, winningLotto);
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

    private PurchasedLottos getPurchasedLottos(PurchaseAmount purchaseAmount) {
        outputView.printLottoCount(purchaseAmount.getLottoCount());
        return new PurchasedLottos(purchaseAmount);
    }

    private void showPurchasedLottos(PurchasedLottos purchasedLottos) {
        for (Lotto purchasedLotto : purchasedLottos.getPurchasedLottos()) {
            outputView.printPurchasedLotto(purchasedLotto.getNumbers());
        }
    }

    private WinningLotto getWinningLotto() {
        while (true) {
            try {
                Lotto winningNumber = getWinningNumber();
                String bonusNumber = getBonusNumber();
                return new WinningLotto(winningNumber, bonusNumber);
            } catch (IllegalArgumentException e) {
                outputView.printError(e);

            }
        }

    }

    private Lotto getWinningNumber() {
        outputView.requestWinningNumber();
        String winningNumber = inputView.inputWinningNumber();
        return Lotto.parseToLotto(winningNumber);
    }

    private String getBonusNumber() {
        outputView.requestBonusNumber();
        return inputView.inputBonusNumber();
    }

    private void calculateLottoResult(PurchaseAmount purchaseAmount, PurchasedLottos purchasedLottos,
                                      WinningLotto winningLotto) {
        LottoResult lottoResult = purchasedLottos.calculateStatistics(winningLotto);
        outputView.printLottoStatistics(lottoResult.getRankCounts());
        Double profitRate = lottoResult.calculateProfitRate(purchaseAmount);
        outputView.printProfitRate(profitRate);
    }

}
