package lotto;

import lotto.domain.Lottos;
import lotto.domain.LottosGenerator;
import lotto.domain.PurchasePrice;
import lotto.input.InputManager;
import lotto.input.PurchasePriceReader;

public class Application {
    public static void main(String[] args) {

        PurchasePrice purchasePrice = getPurchasePrice();
        Lottos lottos = generateLottos(purchasePrice);


    }

    private static PurchasePrice getPurchasePrice() {
        return InputManager.read(new PurchasePriceReader());
    }

    private static Lottos generateLottos(PurchasePrice purchasePrice) {
        return LottosGenerator.generate(purchasePrice);
    }

}
