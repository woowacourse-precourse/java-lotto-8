package lotto.controller;

import lotto.adapter.MissionUtilsNumberGenerator;
import lotto.domain.NumberGenerator;
import lotto.service.LottoGameResult;
import lotto.service.LottoGameService;
import lotto.service.PurchaseAmountValidator;
import lotto.service.WinningInputParser;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public final class LottoController {

    public void run() {
        int amount = readPurchaseAmountWithRetry();
        List<Integer> winning = readWinningNumbersWithRetry();
        int bonus = readBonusNumberWithRetry(winning);

        NumberGenerator generator = new MissionUtilsNumberGenerator();
        LottoGameResult result = LottoGameService.play(amount, winning, bonus, generator);

        OutputView.printPurchase(result.tickets());
        OutputView.printStatistics(result);
    }

    private int readPurchaseAmountWithRetry() {
        while (true) {
            try {
                String raw = InputView.readPurchaseAmount();
                return PurchaseAmountValidator.validate(raw);
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    private List<Integer> readWinningNumbersWithRetry() {
        while (true) {
            try {
                String raw = InputView.readWinningNumbers();
                return WinningInputParser.parseWinning(raw);
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    private int readBonusNumberWithRetry(final List<Integer> winning) {
        while (true) {
            try {
                String raw = InputView.readBonusNumber();
                return WinningInputParser.parseBonus(raw, winning);
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }
}
