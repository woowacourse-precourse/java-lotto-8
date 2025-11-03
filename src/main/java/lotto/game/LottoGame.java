package lotto.game;

import lotto.view.InputView;

public class LottoGame {

    public void run() {

        String purchaseAmountInput = InputView.readPurchaseAmount();
        String winningNumbersInput = InputView.readWinningNumbers();
        String bonusNumberInput = InputView.readBonusNumber();

        // (TODO: 2. 로또 발급)
        // (TODO: 3. 당첨 로직)
        // (TODO: 4. 출력)
        // (TODO: 5. 예외 처리)

        System.out.println("[임시] 입력된 구입 금액: " + purchaseAmountInput);
        System.out.println("[임시] 입력된 당첨 번호: " + winningNumbersInput);
        System.out.println("[임시] 입력된 보너스 번호: " + bonusNumberInput);
    }
}