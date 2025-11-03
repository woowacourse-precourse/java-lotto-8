package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Lotto;
import lotto.util.InputValidator;

public class InputView {

    public static int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.(1,000원 단위)");
        String input = Console.readLine();
        InputValidator.validatePurchaseAmount(input);
        return Integer.parseInt(input);
    }

    public static Lotto readWinningNumbers() {
        System.out.println("\n당첨 번호를 입력해 주세요.(1~45 (,)로 구분");
        String input = Console.readLine();
        return InputValidator.parseWinningNumbers(input);
    }

    public static int readBonusNumber(Lotto winningNumbers) {
        System.out.println("\n보너스 번호를 입력해 주세요.");
        String input = Console.readLine();
        InputValidator.validateBonusNumber(input, winningNumbers);
        return Integer.parseInt(input);
    }
}