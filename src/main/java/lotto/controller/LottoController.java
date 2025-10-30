package lotto.controller;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.Result;
import lotto.domain.WinningNumbers;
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
        try {
            int purchaseAmount = inputView.inputPurchaseAmount();

            List<Lotto> lottos = lottoService.buy(purchaseAmount);
            outputView.outputPurchasedLottos(lottos);

            WinningNumbers winningNumbers = getWinningNumbers();

            Result result = lottoService.evaluate(lottos, winningNumbers);

            outputView.outputStatisticsHeader();
            outputView.outputStatistics(result);

            String profit = lottoService.profitPercent(result, purchaseAmount);
            outputView.outputProfit(profit);
        } catch (IllegalArgumentException ex) {
            outputView.outputError(ex.getMessage());
        }
    }

    private WinningNumbers getWinningNumbers() {
        List<Integer> winning = inputView.inputWinningNumbers();
        int bonus = inputView.inputBonusNumber();
        return new WinningNumbers(winning, bonus);
    }
}
