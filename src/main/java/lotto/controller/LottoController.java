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
        int purchaseAmount;
        List<Lotto> lottos;
        while (true) {
            try {
                purchaseAmount = inputView.inputPurchaseAmount();
                lottos = lottoService.buy(purchaseAmount);
                break;
            } catch (IllegalArgumentException ex) {
                outputView.outputError(ex.getMessage());
            }
        }
        outputView.outputPurchasedLottos(lottos);

        WinningNumbers winningNumbers;
        while (true) {
            try {
                List<Integer> winning = inputView.inputWinningNumbers();
                int bonus = inputView.inputBonusNumber();
                winningNumbers = new WinningNumbers(winning, bonus);
                break;
            } catch (IllegalArgumentException ex) {
                outputView.outputError(ex.getMessage());
            }
        }

        Result result = lottoService.evaluate(lottos, winningNumbers);
        outputView.outputStatisticsHeader();
        outputView.outputStatistics(result);

        String profit = lottoService.profitPercent(result, purchaseAmount);
        outputView.outputProfit(profit);
    }
}
