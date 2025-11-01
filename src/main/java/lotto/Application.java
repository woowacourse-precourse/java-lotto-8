package lotto;

import lotto.domain.Lotto;
import lotto.domain.NumberGenerator;
import lotto.domain.purchasePrice;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        purchasePrice lottoPurchase = new purchasePrice(InputView.inputPurchasePrice());
        OutputView.printPurchaseCount(lottoPurchase.calculateLottoCount());
        Lotto lotto = NumberGenerator.generateRandomNumbers();
        OutputView.printLottoNumbers(lotto.getNumbers());
    }
}
