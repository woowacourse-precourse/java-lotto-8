package lotto;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottoMachine lottoMachine = new LottoMachine();
        
        PurchaseAmount purchaseAmount = createPurchaseAmount(inputView);
        Lottos lottos = lottoMachine.issueMultiple(purchaseAmount.getLottoCount());
        
        outputView.printPurchaseCount(lottos.getCount());
        outputView.printLottos(lottos);
        
        List<Integer> winningNumbers = inputView.readWinningNumbers();
        new Lotto(winningNumbers);
        BonusNumber bonusNumber = createBonusNumber(inputView, winningNumbers);
        
        WinningStatistics statistics = new WinningStatistics(
                lottos,
                winningNumbers,
                bonusNumber.getNumber(),
                purchaseAmount.getAmount()
        );
        
        outputView.printWinningStatistics(statistics);
        outputView.printProfitRate(statistics.calculateProfitRate());
    }

    private static PurchaseAmount createPurchaseAmount(InputView inputView) {
        int amount = inputView.readPurchaseAmount();
        return new PurchaseAmount(amount);
    }

    private static BonusNumber createBonusNumber(InputView inputView, List<Integer> winningNumbers) {
        int number = inputView.readBonusNumber();
        return new BonusNumber(number, winningNumbers);
    }
}
