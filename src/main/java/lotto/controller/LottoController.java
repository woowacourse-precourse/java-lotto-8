package lotto.controller;

import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.LottoNumber;
import lotto.domain.LottoRank;
import lotto.domain.IssuedLotto;
import lotto.domain.PurchaseAmount;
import lotto.dto.LottoDto;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final LottoService lottoService = new LottoService();

    public void run() {
        PurchaseAmount purchaseAmount = getPurchaseAmountWithRetry();
        int lottoQuantity = lottoService.calculateLottoQuantity(purchaseAmount);
        outputView.printLottoQuantity(lottoQuantity);
        IssuedLotto issuedLotto = lottoService.issueLotto(lottoQuantity);
        outputView.printIssuedLotto(issuedLotto.toDto());
        Lotto winningLotto = getLottoWinningNumbersWithRetry();
        LottoNumber bonusNumber = getBonusNumberWithRetry(winningLotto);
        Map<LottoRank, Integer> lottoResults = issuedLotto.calculateResults(
                winningLotto.toDto(), bonusNumber);
        outputView.printWinningStatistics(lottoResults);
        long totalPrize = LottoRank.calculateTotalPrize(lottoResults);
        outputView.printProfitRate(lottoService.calculateProfitRate(totalPrize, purchaseAmount));
    }

    private PurchaseAmount getPurchaseAmountWithRetry() {
        while (true) {
            try {
                String inputPurchaseAmount = inputView.enterLottoAmount();
                return new PurchaseAmount(inputPurchaseAmount);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private Lotto getLottoWinningNumbersWithRetry() {
        while (true) {
            try {
                String inputWinningNumbers = inputView.enterLottoWinningNumbers();
                return lottoService.createWinningLotto(inputWinningNumbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private LottoNumber getBonusNumberWithRetry(Lotto winningLotto) {
        while (true) {
            try {
                String inputBonusNumber = inputView.enterBonusNumber();
                return lottoService.createBonusNumber(inputBonusNumber, winningLotto);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
