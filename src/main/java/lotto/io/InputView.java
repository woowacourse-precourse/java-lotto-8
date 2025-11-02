package lotto.io;

import lotto.validation.BonusNumberInputValidator;
import lotto.validation.LottoNumbersInputValidator;
import lotto.validation.PurchaseInputValidator;
import camp.nextstep.edu.missionutils.Console;

public final class InputView {
    private static final String MESSAGE_INPUT_PURCHASE_AMOUNT = "구입금액을 입력해 주세요.";
    private static final String MESSAGE_INPUT_WINNING_NUMBERS = "당첨 번호를 입력해 주세요.";
    private static final String MESSAGE_INPUT_BONUS_NUMBER = "보너스 번호를 입력해 주세요.";

    public InputView() {
    }

    public String readPurchaseAmount() {
        System.out.println(MESSAGE_INPUT_PURCHASE_AMOUNT);
        String purchaseInput = Console.readLine();
        PurchaseInputValidator.validate(purchaseInput);
        return purchaseInput;
    }

    public static String readWinningNumbers() {
        System.out.println(MESSAGE_INPUT_WINNING_NUMBERS);
        String numbersInput = Console.readLine();
        LottoNumbersInputValidator.validate(numbersInput);
        return numbersInput;
    }

    public static String readBonusNumber() {
        System.out.println(MESSAGE_INPUT_BONUS_NUMBER);
        String bonusInput = Console.readLine();
        BonusNumberInputValidator.validate(bonusInput);
        return bonusInput;
    }
}
