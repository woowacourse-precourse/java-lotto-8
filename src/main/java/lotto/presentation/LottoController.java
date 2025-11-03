package lotto.presentation;

import lotto.application.LottoService;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import lotto.infrastructure.ConsoleInputView;
import lotto.infrastructure.ConsoleOutputView;

import java.util.List;
import java.util.Map;

public class LottoController {
    private final LottoService lottoService;
    private final ConsoleInputView inputView;
    private final ConsoleOutputView outputView;

    public LottoController() {
        this.lottoService = new LottoService();
        this.inputView = new ConsoleInputView();
        this.outputView = new ConsoleOutputView();
    }

    public void run() {
        try {
            int purchaseAmount = inputView.getPurchaseAmount();
            List<Lotto> lottos = lottoService.purchaseLottos(purchaseAmount);
            outputView.printPurchasedLottos(lottos);

            List<Integer> winningNumbersInput = inputView.getWinningNumbers();
            int bonusNumber = inputView.getBonusNumber();
            WinningNumbers winningNumbers = new WinningNumbers(winningNumbersInput, bonusNumber);

            Map<Rank, Integer> results = lottoService.calculateResults(lottos, winningNumbers);
            outputView.printStatistics(results);

            double profitRate = lottoService.calculateProfitRate(purchaseAmount, results);
            outputView.printProfitRate(profitRate);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            throw e;
        }
    }
}

