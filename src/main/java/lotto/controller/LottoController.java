package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.service.LottoService;
import lotto.validation.BonusNumberValidator;
import lotto.validation.PurchaseAmountValidator;
import lotto.validation.WinningNumberValidator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;

public class LottoController {
    private final LottoService lottoService;
    private final InputView inputView;
    private final OutputView outputView;
    private final PurchaseAmountValidator purchaseAmountValidator;
    private final WinningNumberValidator winningNumberValidator;

    public LottoController(LottoService lottoService, InputView inputView, OutputView outputView,
                           PurchaseAmountValidator purchaseAmountValidator, WinningNumberValidator winningNumberValidator) {
        this.lottoService = lottoService;
        this.inputView = inputView;
        this.outputView = outputView;
        this.purchaseAmountValidator = purchaseAmountValidator;
        this.winningNumberValidator = winningNumberValidator;
    }

    public void run() {
        try {
            // 로또 구매
            String purchaseAmount = inputView.inputPurchaseAmount();
            int count = purchaseAmountValidator.getAmount(purchaseAmount);
            List<Lotto> lottos = lottoService.buyLottos(count);

            outputView.outputPurchasedLottos(lottos);

            // 당첨 번호 입력 + 보너스 번호 입력
            String winningNumberInput = inputView.inputWinningNumber();
            List<Integer> winningNumbers = winningNumberValidator.getWinningNumbers(winningNumberInput);
            Lotto winningNumberLotto = new Lotto(winningNumbers);

            String bonusNumberInput = inputView.inputBonusNumber();
            BonusNumberValidator bonusNumberValidator = new BonusNumberValidator(winningNumbers);
            int bonusNumber = bonusNumberValidator.getBonusNumber(bonusNumberInput);

            WinningLotto winningLotto = new WinningLotto(winningNumberLotto, bonusNumber);

            // 당첨 통계 출력
            Map<Rank, Integer> results = lottoService.calculateResults(lottos, winningLotto);
            double profitRate = lottoService.calculateProfitRate(results, count);

            outputView.outputWinningStatistics(results, profitRate);
        } catch (IllegalArgumentException e) {
            outputView.outputError(e.getMessage());
        }
    }
}
