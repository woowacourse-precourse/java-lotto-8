package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Amount;
import lotto.domain.Bonus;
import lotto.domain.WinningLotto;

import static lotto.message.InputMessage.AMOUNT_INPUT_MESSAGE;
import static lotto.message.InputMessage.LOTTO_INPUT_MESSAGE;
import static lotto.message.InputMessage.BONUS_INPUT_MESSAGE;

public class InputView {
    public Amount getAmount() {
        printMessage(AMOUNT_INPUT_MESSAGE.getMessage());
        String amountInput = Console.readLine();
        return new Amount(amountInput);
    }

    public WinningLotto getWinningLotto() {
        printMessage(LOTTO_INPUT_MESSAGE.getMessage());
        String winningLottoInput = Console.readLine();
        return new WinningLotto(winningLottoInput);
    }

    public Bonus getBonus(WinningLotto winningLotto) {
        printMessage(BONUS_INPUT_MESSAGE.getMessage());
        String bonusInput = Console.readLine();
        return new Bonus(bonusInput, winningLotto);
    }

    private void printMessage(String message) {
        System.out.println(message);
    }
}
