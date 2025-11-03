package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import lotto.domain.Lotto;
import lotto.validator.BonusNumberValidator;
import lotto.validator.PurchaseAmountValidator;
import lotto.validator.WinningNumberValidator;

public class InputView {
    private static final String PURCHASE_AMOUNT_MESSAGE = "구입금액을 입력해 주세요.";
    private static final String WINNING_NUMBERS_MESSAGE = "\n당첨 번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_MESSAGE = "\n보너스 번호를 입력해 주세요.";

    public int getPurchaseAmount() {
        System.out.println(PURCHASE_AMOUNT_MESSAGE);
        String input = Console.readLine();
        PurchaseAmountValidator.validate(input);
        return Integer.parseInt(input);
    }

    public Lotto getWinningNumbers() {
        System.out.println(WINNING_NUMBERS_MESSAGE);
        String input = Console.readLine();
        List<Integer> numbers = WinningNumberValidator.validate(input);
        return new Lotto(numbers);
    }

    public int getBonusNumber(Lotto winningNumbers) {
        System.out.println(BONUS_NUMBER_MESSAGE);
        String input = Console.readLine();
        return BonusNumberValidator.validate(input, winningNumbers);
    }
}
