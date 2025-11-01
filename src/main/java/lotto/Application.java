package lotto;

import lotto.domain.BonusNumber;
import lotto.domain.Lottos;
import lotto.domain.LottosGenerator;
import lotto.domain.PurchasePrice;
import lotto.domain.WinningNumbers;
import lotto.input.InputManager;
import lotto.input.PurchasePriceReader;
import lotto.input.WinningNumbersReader;
import lotto.output.LottosPrinter;
import lotto.output.PurchaseCountPrinter;

public class Application {
    public static void main(String[] args) {

        PurchasePrice purchasePrice = inputPurchasePrice();
        printPurchaseCount(purchasePrice);

        Lottos lottos = generateLottos(purchasePrice);
        printLottos(lottos);

        WinningNumbers winningNumbers = inputWinningNumbers();
        BonusNumber bonusNumber = inputBonusNumber(winningNumbers);

    }

    private static PurchasePrice inputPurchasePrice() {
        return InputManager.read(new PurchasePriceReader());
    }

    private static void printPurchaseCount(PurchasePrice purchasePrice) {
        PurchaseCountPrinter.print(purchasePrice.calculateLottoCount());
    }

    private static Lottos generateLottos(PurchasePrice purchasePrice) {
        return LottosGenerator.generate(purchasePrice);
    }

    private static void printLottos(Lottos lottos) {
        LottosPrinter.print(lottos);
    }

    private static WinningNumbers inputWinningNumbers() {
        return InputManager.read(new WinningNumbersReader());
    }

    private static BonusNumber inputBonusNumber(WinningNumbers winningNumbers) {
        return InputManager.readNotSelectedBonusNumber(winningNumbers);
    }


}
