package lotto.controller;

import lotto.util.Validator;
import lotto.view.InputView;

public class LottoController {

    public void run() {
        try {
            String purchaseAmount = InputView.inputPurchaseAmount();
            Validator.validatePurchaseAmount(purchaseAmount);
            int amount = Integer.parseInt(purchaseAmount);

            String winningInput = InputView.inputWinningNumbers();
            Validator.validateWinningNumbers(winningInput);

            String bonusInput = InputView.inputBonusNumber();
            Validator.validateBonusNumber(bonusInput, winningInput);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            run();
        }
    }
}