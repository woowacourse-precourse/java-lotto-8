package lotto.controller;

import lotto.model.Lottos;
import lotto.model.PurchaseAmount;
import lotto.model.WinningStatistics;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoService lottoService;

    public LottoController(InputView inputView, OutputView outputView, LottoService lottoService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoService = lottoService;
    }

    public void run() {
        PurchaseAmount purchaseAmount = readPurchaseAmount();
        int lottoCount = purchaseAmount.lottoCount();

        outputView.outputLottoAmount(lottoCount);
        Lottos lottos = lottoService.generateLottos(lottoCount);
        outputView.outputLottos(lottos);

        readWinningNumbers();
        readBonusNumber();

        WinningStatistics statistics = lottoService.calculateStatistics(purchaseAmount);
        outputView.outputStatistics(statistics);
        outputView.outputProfitRate(statistics.profitRate());
    }

    private PurchaseAmount readPurchaseAmount() {
        outputView.outputStart();
        while (true) {
            try {
                int purchaseInput = inputView.inputPurchase();
                return new PurchaseAmount(purchaseInput);
            } catch (IllegalArgumentException exception) {
                outputView.outputError(exception.getMessage());
                outputView.outputStart();
            }
        }
    }

    private void readWinningNumbers() {
        outputView.outputWinningNumbersPrompt();
        while (true) {
            try {
                lottoService.winningLottoNumbers(inputView.inputWinningLotto());
                return;
            } catch (IllegalArgumentException exception) {
                outputView.outputError(exception.getMessage());
                outputView.outputWinningNumbersPrompt();
            }
        }
    }

    private void readBonusNumber() {
        outputView.outputBonusNumberPrompt();
        while (true) {
            try {
                lottoService.createBonusNumber(inputView.inputBonusNumber());
                return;
            } catch (IllegalArgumentException | IllegalStateException exception) {
                outputView.outputError(exception.getMessage());
                outputView.outputBonusNumberPrompt();
            }
        }
    }
}
