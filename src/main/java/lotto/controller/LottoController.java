package lotto.controller;

import lotto.domain.LottoTickets;
import lotto.domain.WinningNumbers;
import lotto.domain.WinningStatistics;
import lotto.domain.value.Money;
import lotto.service.LottoMachine;
import lotto.service.ProfitCalculator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;
    private final ProfitCalculator profitCalculator;

    public LottoController(InputView inputView, OutputView outputView, LottoMachine lottoMachine,
                           ProfitCalculator profitCalculator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoMachine = lottoMachine;
        this.profitCalculator = profitCalculator;
    }

    public void run() {
        Money purchaseAmount = readPurchaseAmount();
        LottoTickets tickets = purchaseLottos(purchaseAmount);
        WinningNumbers winningNumbers = readWinningNumbers();
        showResults(tickets, winningNumbers, purchaseAmount);
    }

    private Money readPurchaseAmount() {
        while (true) {
            try {
                int amount = inputView.readPurchaseAmount();
                return new Money(amount);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private LottoTickets purchaseLottos(Money purchaseAmount) {
        LottoTickets tickets = lottoMachine.issueMultipleLottos(purchaseAmount);
        outputView.printLottos(tickets);
        return tickets;
    }

    private WinningNumbers readWinningNumbers() {
        List<Integer> winningNumbers = readWinningNumbersWithRetry();
        int bonusNumber = readBonusNumberWithRetry();
        return createWinningNumbers(winningNumbers, bonusNumber);
    }

    private List<Integer> readWinningNumbersWithRetry() {
        while (true) {
            try {
                return inputView.readWinningNumbers();
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private int readBonusNumberWithRetry() {
        while (true) {
            try {
                return inputView.readBonusNumber();
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private WinningNumbers createWinningNumbers(List<Integer> winningNumbers, int bonusNumber) {
        while (true) {
            try {
                return new WinningNumbers(winningNumbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
                bonusNumber = readBonusNumberWithRetry();
            }
        }
    }

    private void showResults(LottoTickets tickets, WinningNumbers winningNumbers, Money purchaseAmount) {
        WinningStatistics statistics = tickets.generateStatistics(winningNumbers);
        outputView.printStatistics(statistics);
        printProfitRate(statistics, purchaseAmount);
    }

    private void printProfitRate(WinningStatistics statistics, Money purchaseAmount) {
        double profitRate = profitCalculator.calculate(purchaseAmount, statistics.getTotalPrize());
        outputView.printProfitRate(profitRate);
    }
}
