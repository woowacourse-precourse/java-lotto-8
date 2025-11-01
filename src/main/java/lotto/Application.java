package lotto;

import lotto.domain.Lottos;
import lotto.domain.PurchasePrice;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        PurchasePrice purchasePrice = new PurchasePrice(InputView.inputPurchasePrice());
        OutputView.printPurchaseCount(purchasePrice.calculateLottoCount());
        Lottos lottos = new Lottos(purchasePrice.calculateLottoCount());
        OutputView.printLottoNumbers(lottos.getLottos());
    }
}
