package lotto.adapter.in;

import lotto.application.required.InputHandler;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.PayAmount;

import java.util.List;
import java.util.function.Supplier;

import static lotto.validation.Validation.*;
import static lotto.adapter.in.InputParser.*;

public class ConsoleInputHandler implements InputHandler {

    private ConsoleInputView consoleInputView;

    public ConsoleInputHandler() {
        this.consoleInputView = new ConsoleInputView();
    }

    public PayAmount readPayAmount() {
        return retryUntilSuccess(() -> {
            String input = consoleInputView.readPayAmount();
            validateStringToInteger(input);
            Integer pay_amount = parsePayAmount(input);
            return new PayAmount(pay_amount);
        });
    }

    public Lotto readWinningLottoNumbers() {
        return retryUntilSuccess(() -> {
            String input = consoleInputView.readWinningLottoNumbers();
            validateStringToListInteger(input);
            List<Integer> winning_numbers = parseWinningLottoNumbers(input);
            return new Lotto(winning_numbers);
        });
    }

    public BonusNumber readBonusNumber(Lotto winningLotto) {
        return retryUntilSuccess(() -> {
            String input = consoleInputView.readBonusNumber();
            validateStringToInteger(input);
            Integer bonus_number = parseBonusNumber(input);
            return BonusNumber.of(bonus_number, winningLotto);
        });
    }

    private <T> T retryUntilSuccess(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get(); // 함수 실행
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
