package lotto.controller;

import java.util.function.Supplier;
import lotto.dto.GameResultDto;
import lotto.io.InputView;
import lotto.io.OutputFormatter;
import lotto.io.OutputView;
import lotto.service.LottoGameService;


public class LottoGameController {

    private final InputView inputView;
    private final OutputView outputView;
    private final OutputFormatter formatter;
    private final LottoGameService gameService;

    public LottoGameController(InputView inputView,
                               OutputView outputView,
                               OutputFormatter formatter,
                               LottoGameService gameService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.formatter = formatter;
        this.gameService = gameService;
    }

    public void run() {
        int purchaseAmount = Integer.parseInt(retryUntilSuccess(inputView::readPurchaseAmount));
        String winningNumbers = retryUntilSuccess(inputView::readWinningNumbers);
        String bonusNumber = retryUntilSuccess(inputView::readBonusNumber);

        GameResultDto result = gameService.runGame(purchaseAmount,
                winningNumbers,
                bonusNumber);

        outputView.printLines(formatter.toLottoLines(result.getTickets()));
        outputView.printLines(formatter.toStatisticsLines(result.getRankCounts()));
        outputView.printLine(formatter.toYieldLine(result.getYield()));
    }

    private <T> T retryUntilSuccess(Supplier<T> task) {
        while (true) {
            try {
                return task.get();
            } catch (IllegalArgumentException e) {
                outputView.printLine(e.getMessage());
            }
        }
    }
}
