package lotto;

import lotto.domain.Lottos;
import lotto.domain.LottosGenerator;
import lotto.domain.PurchasePrice;
import lotto.domain.WinningNumbers;
import lotto.input.InputManager;
import lotto.input.PurchasePriceReader;
import lotto.input.WinningNumbersReader;

public class Application {
    public static void main(String[] args) {

        PurchasePrice purchasePrice = inputPurchasePrice();
        Lottos lottos = generateLottos(purchasePrice);
        WinningNumbers winningNumbers = inputWinningNumbers();

    }

    private static PurchasePrice inputPurchasePrice() {
        return InputManager.read(new PurchasePriceReader());
    }

    private static Lottos generateLottos(PurchasePrice purchasePrice) {
        return LottosGenerator.generate(purchasePrice);
    }

    private static WinningNumbers inputWinningNumbers() {
        return InputManager.read(new WinningNumbersReader());
    }


}
