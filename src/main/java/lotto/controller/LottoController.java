package lotto.controller;

import lotto.util.Parser;
import lotto.util.Validator;
import lotto.view.InputView;

import java.util.List;

public class LottoController {

    public void run() {
        try {
            // 구입 금액 입력 및 검증
            String purchaseAmountInput = InputView.inputPurchaseAmount();
            Validator.validatePurchaseAmount(purchaseAmountInput);
            int amount = Parser.toIntStrict(purchaseAmountInput, "[ERROR] 구입 금액은 숫자여야 합니다.");

            // 당첨 번호 입력 및 검증
            String winningInput = InputView.inputWinningNumbers();
            Validator.validateWinningNumbers(winningInput);
            List<Integer> winningNumbers = Parser.csvToIntList(winningInput, "[ERROR] 로또 번호는 숫자여야 합니다.");

            // 보너스 번호 입력 및 검증
            String bonusInput = InputView.inputBonusNumber();
            Validator.validateBonusNumber(bonusInput, winningInput);
            int bonus = Parser.toIntStrict(bonusInput, "[ERROR] 보너스 번호는 숫자여야 합니다.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            run();
        } finally {
            InputView.close();
        }
    }
}
