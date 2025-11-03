package lotto.controller;

import lotto.model.*;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class Controller {
    private static final InputView inputView = new InputView();
    private static final PurchaseAmount purchaseAmount = new PurchaseAmount();
    private static final LottoGenerator lottoGenerator = new LottoGenerator();
    private static final OutputView outputView = new OutputView();
    private static final LottoStatistics lottoStatistics = new LottoStatistics();

    public void run() {
        while (true) {
            try {
                int price = inputView.inputPrice();
                LottoData data = prepareLottoData(price);
                printStatistics(data, price);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private LottoData prepareLottoData(int price) {
        while (true) {
            try {
                int lottoAmount = purchaseAmount.decidePurchaseAmount(price);
                outputView.outputLottoAmount(lottoAmount);

                Lottos lottos = lottoGenerator.generateAutoLottos(lottoAmount);
                outputView.outputPurchaseLottos(lottos.getLottoRepository());

                Lotto winningLotto = lottoGenerator.generateWinningLotto(inputView.inputWinningNumbers());
                BonusNumber bonusNumber = new BonusNumber(inputView.inputBonusNumber(), winningLotto.getNumbers());

                return new LottoData(lottos, winningLotto, bonusNumber);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void printStatistics(LottoData data, int price) {
        List<StatisticsDto> statistics = lottoStatistics.calculateStatistics(
                data.winningLotto(), data.lottos().getLottoRepository(), data.bonusNumber().getNumber());

        int totalPrize = lottoStatistics.calculateTotalPrize(statistics);
        double profitRate = lottoStatistics.calculateProfitRate(totalPrize, price);
        outputView.outputStatistics(statistics, profitRate);
    }
}
