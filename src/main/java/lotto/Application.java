package lotto;

import lotto.domain.PurchasePrice;
import lotto.input.InputManager;
import lotto.input.PurchasePriceReader;

public class Application {
    public static void main(String[] args) {

        PurchasePrice purchasePrice = getPurchasePrice();
        
    }

    private static PurchasePrice getPurchasePrice() {
        return InputManager.read(new PurchasePriceReader());
    }
}
