package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Money;
import lotto.domain.WinningNumber;
import lotto.util.ParseAny;

public class InputView {
    public Money inputMoney() {
        System.out.println("구입금액을 입력해 주세요.");
        while (true) {
            try {
                return new Money(ParseAny.parseInt(Console.readLine().trim()));
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public WinningNumber inputWinningNumber() {
        String winningNumbers = inputWinningNumberString();
        int bonusNumber = inputBonusNumber();

        try {
            return WinningNumber.of(winningNumbers, bonusNumber);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return inputWinningNumber();
        }
    }

    private String inputWinningNumberString() {
        System.out.println("당첨 번호를 입력해 주세요.");
        return Console.readLine().trim();
    }

    private int inputBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
        while (true) {
            try {
                return ParseAny.parseInt(Console.readLine().trim());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
