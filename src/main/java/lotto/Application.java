package lotto;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottoMachine lottoMachine = new LottoMachine();
        
        PurchaseAmount purchaseAmount = readPurchaseAmountWithRetry(inputView);
        Lottos lottos = lottoMachine.issueMultiple(purchaseAmount.getLottoCount());
        
        outputView.printPurchaseCount(lottos.getCount());
        outputView.printLottos(lottos);
        System.out.println();
        
        List<Integer> winningNumbers = readWinningNumbersWithRetry(inputView);
        BonusNumber bonusNumber = readBonusNumberWithRetry(inputView, winningNumbers);
        
        WinningStatistics statistics = new WinningStatistics(
                lottos,
                winningNumbers,
                bonusNumber.getNumber(),
                purchaseAmount.getAmount()
        );
        
        outputView.printWinningStatistics(statistics);
        outputView.printProfitRate(statistics.calculateProfitRate());
    }

    private static PurchaseAmount readPurchaseAmountWithRetry(InputView inputView) {
        while (true) {
            try {
                int amount = inputView.readPurchaseAmount();
                return new PurchaseAmount(amount);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static List<Integer> readWinningNumbersWithRetry(InputView inputView) {
        while (true) {
            try {
                List<Integer> winningNumbers = inputView.readWinningNumbers();
                new Lotto(winningNumbers);
                return winningNumbers;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static BonusNumber readBonusNumberWithRetry(InputView inputView, List<Integer> winningNumbers) {
        while (true) {
            try {
                int number = inputView.readBonusNumber();
                return new BonusNumber(number, winningNumbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
