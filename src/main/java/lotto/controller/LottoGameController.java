package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;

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

        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        Map<Rank, Integer> results = lottoService.calculateResults(purchasedLottos, winningLotto);

        OutputView.printWinningStatistics(results);
        double profitRate = lottoService.calculateProfitRate(purchaseAmount, results);
        OutputView.printProfitRate(profitRate);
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

    private WinningLotto readWinningLottoWithRetry() {
        Lotto winningNumbers = readWinningNumbersWithRetry();
        int bonusNumber = readBonusNumberWithRetry(winningNumbers); // 보너스 번호는 당첨 번호와 중복 검사
        return new WinningLotto(winningNumbers, bonusNumber);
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