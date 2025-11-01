package lotto;

import lotto.domain.Lotto;
import lotto.domain.LottoGenerator;
import lotto.domain.purchasePrice;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        purchasePrice lottoPurchase = new purchasePrice(InputView.inputPurchasePrice());
        OutputView.printPurchaseCount(lottoPurchase.calculateLottoCount());
        Lotto lotto = LottoGenerator.generateRandomNumbers();
        OutputView.printLottoNumbers(lotto.getNumbers());
    }
}
