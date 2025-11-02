package lotto.controller;

import java.util.List;
import lotto.domain.*;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    
    public void run() {
        PurchasePrice purchasePrice = buyLotto();

        Lottos lottos = generateLottos(purchasePrice);
        OutputView.printLottoNumbers(lottos.getLottos());

        WinnerNumber winnerNumber = InputView.inputWinnerNumber();
        LottoResult lottoResult = calculateLottoResult(lottos, winnerNumber);

        printResult(lottoResult, purchasePrice);
    }

    private PurchasePrice buyLotto() {
        PurchasePrice purchasePrice = InputView.inputPurchasePrice();
        OutputView.printPurchaseCount(purchasePrice.calculateLottoCount());
        return purchasePrice;
    }

    private Lottos generateLottos(PurchasePrice purchasePrice) {
        return new Lottos(purchasePrice.calculateLottoCount());
    }

    private LottoResult calculateLottoResult(Lottos lottos, WinnerNumber winnerNumber) {
        List<LottoReward> rewards = lottos.compareWinnerNumbers(winnerNumber);
        return new LottoResult(rewards);
    }

    private void printResult(LottoResult lottoResult, PurchasePrice purchasePrice) {
        OutputView.printLottoStatistics(lottoResult.getLottoResult());

        LottoPrize lottoPrize = lottoResult.calculateTotalPrize();
        double profit = lottoPrize.calculateProfit(purchasePrice.getPurchasePrice());
        OutputView.printLottoProfit(profit);
    }
}
