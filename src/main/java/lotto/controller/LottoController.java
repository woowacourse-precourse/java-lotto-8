package lotto.controller;

import lotto.domain.*;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    public void run() {
        LottoGame lottoGame = new LottoGame(readPurchaseAmount());
        Lottos lottos = lottoGame.publishAutoLottos();

        OutputView.printPurchaseCount(lottos.size());
        OutputView.printLottos(lottos.toList());

        WinningLotto winningLotto = readWinningLotto();

        LottoGameResult result = LottoGameResult.of(lottos, winningLotto);

        OutputView.printResult(result.counts());
        OutputView.printProfitRate(result.profitRate(lottoGame.purchaseAmount()));
    }

    private long readPurchaseAmount() {
        while (true) {
            try {
                return InputView.inputPurchaseAmount();
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    private WinningLotto readWinningLotto() {
        while (true) {
            try {
                return new WinningLotto(
                        InputView.inputWinningNumbers(),
                        InputView.inputBonusNumber()
                );
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }
}
