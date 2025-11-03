package lotto;

import java.util.List;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    public LottoController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoMachine = new LottoMachine();
    }

    public void run() {
        int purchaseAmount = readPurchaseAmountWithRetry();
        List<Lotto> lottos = lottoMachine.purchaseLottos(purchaseAmount);
        outputView.printPurchaseResult(lottos);

        WinningLotto winningLotto = readWinningLottoWithRetry();
        LottoResult result = new LottoResult(lottos, winningLotto, purchaseAmount);
        outputView.printWinningStatistics(result);
    }

    private int readPurchaseAmountWithRetry() {
        while (true) {
            try {
                return inputView.readPurchaseAmount();
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private WinningLotto readWinningLottoWithRetry() {
        while (true) {
            try {
                Lotto winningNumbers = inputView.readWinningNumbers();
                int bonusNumber = inputView.readBonusNumber();
                return new WinningLotto(winningNumbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }
}
