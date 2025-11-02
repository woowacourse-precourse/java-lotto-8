package lotto;

import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.LottoMatcher;
import lotto.domain.PurchaseAmount;
import lotto.domain.Rank;
import lotto.domain.RateOfReturn;
import lotto.domain.WinningNumbers;
import lotto.input.InputHandler;
import lotto.view.OutputHandler;
import java.util.List;
import java.util.Map;

public class LottoProgram {
    private final InputHandler inputHandler;
    private final OutputHandler outputHandler;
    private final LottoMachine lottoMachine;

    public LottoProgram() {
        this.inputHandler = new InputHandler();
        this.outputHandler = new OutputHandler();
        this.lottoMachine = new LottoMachine();
    }

    public void run() {
        PurchaseAmount purchaseAmount = inputHandler.readPurchaseAmount();
        List<Lotto> lottos = purchaseAndPrintLottos(purchaseAmount);
        WinningNumbers winningNumbers = inputHandler.readWinningNumbers();
        BonusNumber bonusNumber = inputHandler.readBonusNumber(winningNumbers);
        calculateAndPrintResults(lottos, winningNumbers, bonusNumber, purchaseAmount);
    }

    private List<Lotto> purchaseAndPrintLottos(PurchaseAmount purchaseAmount) {
        List<Lotto> lottos = lottoMachine.purchase(purchaseAmount.quantity());
        outputHandler.printPurchaseMessage(purchaseAmount.quantity());
        outputHandler.printLottos(lottos);
        return lottos;
    }

    private void calculateAndPrintResults(List<Lotto> lottos,
                                          WinningNumbers winningNumbers,
                                          BonusNumber bonusNumber,
                                          PurchaseAmount purchaseAmount) {
        Map<Rank, Integer> rankCounts = LottoMatcher.calculateResults(
                lottos, winningNumbers, bonusNumber);
        long totalPrize = LottoMatcher.calculateTotalPrize(rankCounts);
        double rateOfReturn = RateOfReturn.calculate(totalPrize, purchaseAmount.value());
        outputHandler.printStatistics(rankCounts);
        outputHandler.printRateOfReturn(rateOfReturn);
    }
}

