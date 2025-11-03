package lotto.controller;

import lotto.model.LottoGenerator;
import lotto.model.Lottos;
import lotto.model.PurchaseAmount;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Controller {
    private static InputView inputView = new InputView();
    private static PurchaseAmount purchaseAmount = new PurchaseAmount();
    private static LottoGenerator lottoGenerator = new LottoGenerator();
    private static OutputView outputView = new OutputView();

    public void run(){
        int price = inputView.inputPrice();
        int lottoAmount = purchaseAmount.decidePurchaseAmount(price);
        outputView.outputLottoAmount(lottoAmount);

        Lottos lottos = lottoGenerator.generateAutoLottos(lottoAmount);
        outputView.outputPurchaseLottos(lottos.getLottoRepository());
    }
}
