package lotto.controller;

import lotto.domain.model.Tickets;
import lotto.domain.model.WinningNumbers;
import lotto.domain.model.result.Results;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {
    private final LottoService lottoService;

    public LottoController(LottoService lottoService) {
        this.lottoService = lottoService;
    }

    public void run() {

        long purchase = InputView.readPurchaseAmount();
        Tickets tickets = lottoService.purchase(purchase);
        OutputView.printPurchased(tickets);

        WinningNumbers winningNumbers = readWinningNumbersWithRetry();
        Results results = lottoService.summarize(tickets, winningNumbers, purchase);
        OutputView.printResults(results);

    }

    private WinningNumbers readWinningNumbersWithRetry() {
        while (true) {
            try {
                List<Integer> sixNumbers = InputView.readWinningSix();
                int bonus = InputView.readBonus();
                return lottoService.createWinningNumbers(sixNumbers, bonus);
            } catch(IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }
}
