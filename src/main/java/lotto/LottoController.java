package lotto;

import java.util.List;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;
    
    public LottoController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoMachine = new LottoMachine();
    }
    
    public void run() {
        try {
            int purchaseAmount = inputView.readPurchaseAmount();
            List<Lotto> lottos = lottoMachine.buyLottos(purchaseAmount);
            outputView.printLottos(lottos);
            
            List<Integer> winningNumbers = inputView.readWinningNumbers();
            int bonusNumber = inputView.readBonusNumber();
            WinningNumbers winningNumbersObj = new WinningNumbers(winningNumbers, bonusNumber);
            
            WinningStatistics statistics = new WinningStatistics(lottos, winningNumbersObj, purchaseAmount);
            outputView.printWinningStatistics(statistics);
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            run();
        }
    }
}