package lotto;

import java.util.List;
import java.util.Map;

public class LottoGame {

    private List<Lotto> lottos;
    private WinningLotto winningLotto;
    private int purchaseAmount;

    public void run() {
        setupPurchase();
        issueLottos();
        printLottos();
        setupWinningNumbers();
        showResults();
    }

    private void setupPurchase() {
        while (true) {
            try {
                String amountInput = InputReader.readPurchaseAmount();
                int amount = InputParser.parsePurchaseAmount(amountInput);
                InputValidator.validatePurchaseAmount(amount);
                this.purchaseAmount = amount;
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void issueLottos() {
        this.lottos = LottoIssuer.issue(this.purchaseAmount);
    }

    private void printLottos() {
        OutputPrinter.printLottoCount(this.lottos.size());
        OutputPrinter.printLottos(this.lottos);
    }

    private void setupWinningNumbers() {
        List<Integer> winningNumbers = readWinningNumbersWithRetry();
        int bonusNumber = readBonusNumberWithRetry(winningNumbers);
        this.winningLotto = new WinningLotto(winningNumbers, bonusNumber);
    }

    private List<Integer> readWinningNumbersWithRetry() {
        while (true) {
            try {
                String numbersInput = InputReader.readWinningNumbers();
                List<Integer> numbers = InputParser.parseWinningNumbers(numbersInput);
                InputValidator.validateWinningNumbers(numbers);
                return numbers;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int readBonusNumberWithRetry(List<Integer> winningNumbers) {
        while (true) {
            try {
                String bonusInput = InputReader.readBonusNumber();
                int bonusNumber = InputParser.parseBonusNumber(bonusInput);
                InputValidator.validateBonusNumber(bonusNumber, winningNumbers);
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void showResults() {
        Calculator calculator = new Calculator();
        Map<Rank, Integer> statistics = calculator.calculateStatistics(this.lottos, this.winningLotto);
        double profitRate = calculator.calculateProfitRate(statistics, this.purchaseAmount);

        OutputPrinter.printStatisticsHeader();
        OutputPrinter.printStatistics(statistics);
        OutputPrinter.printProfitRate(profitRate);
    }
}
