package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Set;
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

    public WinningNumber inputWinningAndBonusNumber() {
        Set<Integer> winningNumbers = inputWinningNumber();
        int bonusNumber = inputBonusNumber(winningNumbers);

        return new WinningNumber(winningNumbers, bonusNumber);
    }

    private Set<Integer> inputWinningNumber() {
        while (true) {
            System.out.println("당첨 번호를 입력해 주세요.");
            String winningNumbers = Console.readLine().trim();
            try {
                Set<Integer> numbers = ParseAny.parseSet(winningNumbers);
                for (int winningNumber : numbers) {
                    WinningNumber.requireRange(winningNumber);
                }
                return numbers;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int inputBonusNumber(Set<Integer> winningNumbers) {
        while (true) {
            System.out.println("보너스 번호를 입력해 주세요.");
            try {
                int bonusNumber = ParseAny.parseInt(Console.readLine().trim());
                WinningNumber.requireRange(bonusNumber);
                if (winningNumbers.contains(bonusNumber)) {
                    throw new IllegalArgumentException("[ERROR] 당첨 번호와 보너스 번호는 동일할 수 없습니다.");
                }
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
