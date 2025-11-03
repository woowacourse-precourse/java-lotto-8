package lotto;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        
        PurchaseAmount purchaseAmount = createPurchaseAmount(inputView);
        List<Integer> winningNumbers = inputView.readWinningNumbers();
        Lotto winningLotto = new Lotto(winningNumbers);
        BonusNumber bonusNumber = createBonusNumber(inputView, winningNumbers);
    }

    private static PurchaseAmount createPurchaseAmount(InputView inputView) {
        int amount = inputView.readPurchaseAmount();
        return new PurchaseAmount(amount);
    }

    private static BonusNumber createBonusNumber(InputView inputView, List<Integer> winningNumbers) {
        int number = inputView.readBonusNumber();
        return new BonusNumber(number, winningNumbers);
    }
}
