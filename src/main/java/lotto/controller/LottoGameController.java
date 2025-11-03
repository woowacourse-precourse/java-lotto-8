package lotto.controller;

import lotto.domain.Lotto;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoGameController {

    private final LottoService lottoService;

    public LottoGameController() {
        this.lottoService = new LottoService();
    }

    public void run() {
        int purchaseAmount = readPurchaseAmountWithRetry();
        Lotto winningNumbers = readWinningNumbersWithRetry();
        int bonusNumber = readBonusNumberWithRetry(winningNumbers);

        List<Lotto> purchasedLottos = lottoService.buyLottos(purchaseAmount);
        OutputView.printPurchasedLottos(purchasedLottos);

    }

    // 구입 금액 입력
    private int readPurchaseAmountWithRetry() {
        while (true) {
            try {
                return InputView.readPurchaseAmount();
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    // 당첨 번호 입력
    private Lotto readWinningNumbersWithRetry() {
        while (true) {
            try {
                return InputView.readWinningNumbers();
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    // 보너스 번호 입력
    private int readBonusNumberWithRetry(Lotto winningNumbers) {
        while (true) {
            try {
                return InputView.readBonusNumber(winningNumbers);
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }
}