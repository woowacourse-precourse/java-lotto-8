package lotto;

import lotto.domain.purchasePrice;
import lotto.view.InputView;

public class Application {
    public static void main(String[] args) {
        purchasePrice lottoPurchase = new purchasePrice(InputView.inputPurchasePrice());
        System.out.println(lottoPurchase.calculateLottoCount());
    }
}
