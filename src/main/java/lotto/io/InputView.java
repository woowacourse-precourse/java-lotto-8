package lotto.io;

import lotto.validation.BonusNumberInputValidator;
import lotto.validation.LottoNumbersInputValidator;
import lotto.validation.PurchaseInputValidator;
import camp.nextstep.edu.missionutils.Console;

public final class InputView {
    private static final String MESSAGE_INPUT_PURCHASE_AMOUNT = "구입금액을 입력해 주세요.";
    private static final String MESSAGE_INPUT_WINNING_NUMBERS = "당첨 번호를 입력해 주세요.";
    private static final String MESSAGE_INPUT_BONUS_NUMBER = "보너스 번호를 입력해 주세요.";

    private final PurchaseInputValidator purchaseInputValidator = new PurchaseInputValidator();
    private final LottoNumbersInputValidator lottoNumbersInputValidator = new LottoNumbersInputValidator();
    private final BonusNumberInputValidator bonusNumberInputValidator = new BonusNumberInputValidator();

    public InputView() {
    }

    public String readPurchaseAmount() {
        System.out.println(MESSAGE_INPUT_PURCHASE_AMOUNT);
        String purchaseInput = Console.readLine();
        purchaseInputValidator.validate(purchaseInput);
        return purchaseInput;
    }

    public String readWinningNumbers() {
        System.out.println(MESSAGE_INPUT_WINNING_NUMBERS);
        String numbersInput = Console.readLine();
        lottoNumbersInputValidator.validate(numbersInput);
        return numbersInput;
    }

    public String readBonusNumber() {
        System.out.println(MESSAGE_INPUT_BONUS_NUMBER);
        String bonusInput = Console.readLine();
        bonusNumberInputValidator.validate(bonusInput);
        return bonusInput;
    }
}
