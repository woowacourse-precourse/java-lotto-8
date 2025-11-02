package lotto.controller;


import lotto.domain.LottoResult;
import lotto.domain.PurchaseAmount;
import lotto.domain.WinLotto;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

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
        PurchaseAmount amount = readPurchaseAmount();
        var userLottos = lottoService.issueLottos(amount);
        outputView.printPurchasedLottos(userLottos);

        WinLotto winLotto = readWinningLotto();

        LottoResult lottoResult = lottoService.createResult(userLottos, winLotto, amount);
        outputView.printStatistics(lottoResult);
    }

    private PurchaseAmount readPurchaseAmount() {
        while (true) {
            try {
                int raw = inputView.readPurchaseAmount();
                return new PurchaseAmount(raw);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private WinLotto readWinningLotto() {
        while (true) {
            try {
                List<Integer> winNums = inputView.readWinningNumbers();
                int bonus = inputView.readBonusNumber();
                return lottoService.createWinningLotto(winNums, bonus);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }
}
