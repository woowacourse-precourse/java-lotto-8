package lotto;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private final InputValidator validator;

    public InputView() {
        this.validator = new InputValidator();
    }

    public int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        String input = Console.readLine();
        return validator.validatePurchaseAmount(input);
    }

    public Lotto readWinningNumbers() {
        System.out.println();
        System.out.println("당첨 번호를 입력해 주세요.");
        String input = Console.readLine();
        return new Lotto(validator.validateWinningNumbers(input));
    }

    public int readBonusNumber() {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
        String input = Console.readLine();
        return validator.validateBonusNumber(input);
    }
}
