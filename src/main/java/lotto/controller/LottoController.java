package lotto.controller;

import lotto.domain.*;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.function.Supplier;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    public LottoController(InputView inputView, OutputView outputView, LottoMachine lottoMachine) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoMachine = lottoMachine;
    }

    public void run() {
        int purchaseAmount = readPurchaseAmount();
        List<Lotto> lottos = purchaseLottos(purchaseAmount);
        outputView.printPurchaseResult(lottos);

        WinningLotto winningLotto = createWinningLotto();
        LottoResult lottoResult = calculateResult(lottos, winningLotto);

        printResult(lottoResult, purchaseAmount);
    }

    private int readPurchaseAmount() {
        return retryOnException(() -> inputView.readPurchaseAmount());
    }

    private List<Lotto> purchaseLottos(int purchaseAmount) {
        return lottoMachine.purchaseLottos(purchaseAmount);
    }

    private WinningLotto createWinningLotto() {
        List<Integer> winningNumbers = retryOnException(() -> inputView.readWinningNumbers());
        Lotto winningLotto = retryOnException(() -> new Lotto(winningNumbers));
        int bonusNumber = retryOnException(() -> inputView.readBonusNumber());
        return retryOnException(() -> new WinningLotto(winningLotto, bonusNumber));
    }

    private LottoResult calculateResult(List<Lotto> lottos, WinningLotto winningLotto) {
        LottoResult lottoResult = new LottoResult();
        for (Lotto lotto : lottos) {
            Rank rank = winningLotto.match(lotto);
            lottoResult.addRank(rank);
        }
        return lottoResult;
    }

    private void printResult(LottoResult lottoResult, int purchaseAmount) {
        double profitRate = lottoResult.calculateProfitRate(purchaseAmount);
        outputView.printStatistics(lottoResult, profitRate);
    }

    private <T> T retryOnException(Supplier<T> supplier) {
        try {
            return supplier.get();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return retryOnException(supplier);
        }
    }
}

