package lotto.controller;

import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoGameController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoService lottoService;

    public LottoGameController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoService = new LottoService();
    }

    public void run() {
        try {
            PurchaseAmount purchaseAmount = readPurchaseAmount();
            Lottos lottos = lottoService.issueLottos(purchaseAmount);

            outputView.printLottoCount(lottos.getLottoCount());
            outputView.printLottos(lottos);

            WinningLotto winningLotto = readWinningLotto();

            Map<Rank, Integer> statistics = lottoService.calculateStatistics(lottos, winningLotto);
            outputView.printStatistics(statistics);

            double profitRate = lottoService.calculateProfitRate(statistics, purchaseAmount.getAmount());
            outputView.printProfitRate(profitRate);

        } catch (IllegalArgumentException e) {
            outputView.printErrorMessage(e.getMessage());
        }
    }

    private PurchaseAmount readPurchaseAmount() {
        while (true) {
            try {
                return inputView.readPurchaseAmount();
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private WinningLotto readWinningLotto() {
        Lotto winningNumbers = readWinningNumbers();
        while (true) {
            try {
                int bonusNumber = inputView.readBonusNumber();
                return new WinningLotto(winningNumbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private Lotto readWinningNumbers() {
        while (true) {
            try {
                return inputView.readWinningNumbers();
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }
}