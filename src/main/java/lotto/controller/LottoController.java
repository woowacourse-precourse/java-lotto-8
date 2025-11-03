package lotto.controller;

import lotto.domain.model.*;
import lotto.domain.generator.LottoGenerator;
import lotto.domain.service.ResultCalculator;
import lotto.domain.validator.LottoValidator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;

public class LottoController {

    private static final int LOTTO_PRICE = 1000;

    public void run() {
        int purchaseAmount = readValidPurchaseAmount();
        int ticketCount = purchaseAmount / LOTTO_PRICE;
        List<Lotto> tickets = LottoGenerator.generateTickets(ticketCount);

        OutputView.printTicketCount(ticketCount);
        OutputView.printLottos(tickets);

        List<Integer> winningNumbers = readValidWinningNumbers();
        int bonusNumber = readValidBonusNumber(winningNumbers);

        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);
        Map<Rank, Integer> result = ResultCalculator.calculate(tickets, winningLotto);

        OutputView.printStatistics(result);
        double profitRate = ResultCalculator.calculateProfitRate(result, purchaseAmount);
        OutputView.printProfit(profitRate);
    }

    private int readValidPurchaseAmount() {
        while (true) {
            try {
                int amount = InputView.readPurchaseAmount();
                LottoValidator.validatePurchaseAmount(amount);
                return amount;
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    private List<Integer> readValidWinningNumbers() {
        while (true) {
            try {
                return InputView.readWinningNumbers();
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    private int readValidBonusNumber(List<Integer> winningNumbers) {
        while (true) {
            try {
                return InputView.readBonusNumber(winningNumbers);
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }
}