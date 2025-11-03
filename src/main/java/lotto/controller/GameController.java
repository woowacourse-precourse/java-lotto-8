package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.WinningLotto;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;
import java.util.List;


public class GameController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoService lottoService;

    public GameController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoService = new LottoService();
    }

    public void run() {
        int purchaseAmount = readPurchaseAmountWithRetry();
        int lottoCount = lottoService.calculateLottoCount(purchaseAmount);

        List<Lotto> purchasedLottos = lottoService.generateLottos(lottoCount);
        outputView.printPurchasedLottos(purchasedLottos);

        Lotto winningLottoNumbers = readWinningNumbersWithRetry();
        WinningLotto winningLotto = readBonusNumberWithRetry(winningLottoNumbers);

        LottoResult result = new LottoResult(purchasedLottos, winningLotto);
        outputView.printStatistics(result);
        outputView.printROI(result.calculateROI(purchaseAmount));
    }

    private int readPurchaseAmountWithRetry() {
        while (true) {
            try {
                return inputView.readPurchaseAmount();
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private Lotto readWinningNumbersWithRetry() {
        while (true) {
            try {
                List<Integer> numbers = inputView.readWinningNumbers();
                return new Lotto(numbers);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private WinningLotto readBonusNumberWithRetry(Lotto winningNumbers) {
        while (true) {
            try {
                int bonusNumber = inputView.readBonusNumber();
                return new WinningLotto(winningNumbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }
}
