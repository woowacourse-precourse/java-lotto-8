package lotto;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputHandler inputHandler = new InputHandler();
        LottoGenerator lottoGenerator = new LottoGenerator();
        LottoPrinter lottoPrinter = new LottoPrinter();
        WinningCalculator winningCalculator = new WinningCalculator();
        ProfitCalculator profitCalculator = new ProfitCalculator();
        ResultPrinter resultPrinter = new ResultPrinter();

        PurchaseAmount purchaseAmount = inputHandler.readPurchaseAmount();
        List<Lotto> lottos = lottoGenerator.generateLottos(purchaseAmount.getLottoCount());
        lottoPrinter.printLottos(lottos);

        Lotto winningLotto = inputHandler.readWinningNumbers();
        int bonusNumber = inputHandler.readBonusNumber(winningLotto);

        WinningResult result = winningCalculator.calculate(lottos, winningLotto, bonusNumber);
        double profitRate = profitCalculator.calculateProfitRate(
                result.getTotalPrize(), purchaseAmount.getAmount());

        resultPrinter.printStatistics(result);
        resultPrinter.printProfitRate(profitRate);
    }
}
