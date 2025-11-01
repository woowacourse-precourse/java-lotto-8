package lotto.view;

import lotto.model.BonusNumber;
import lotto.model.Lotto;
import lotto.model.PayAmount;

import java.util.List;
import java.util.function.Supplier;

import static lotto.model.LottoConstants.LOTTO_LAST_NUMBER;
import static lotto.model.LottoConstants.LOTTO_START_NUMBER;
import static lotto.validation.Validation.*;
import static lotto.view.InputParser.*;

public class ConsoleInputHandler {

    private ConsoleInputView consoleInputView;

    public ConsoleInputHandler(ConsoleInputView consoleInputView) {
        this.consoleInputView = consoleInputView;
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
            List<Integer> winning_numbers = parseWinningNumbers(input);
            return new Lotto(winning_numbers);
        });
    }

    public BonusNumber readBonusNumber(Lotto golden_lotto) {
        return retryUntilSuccess(() -> {
            String input = consoleInputView.readBonusNumber();
            validateStringToInteger(input);
            Integer bonus_number = parseBonusNumber(input);
            return BonusNumber.of(bonus_number, golden_lotto);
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
