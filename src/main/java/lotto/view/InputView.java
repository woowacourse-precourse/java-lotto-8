package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Set;
import lotto.domain.Money;
import lotto.domain.WinningNumber;
import lotto.util.ParseAny;
import lotto.validator.LottoValidator;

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
        while (true) {
            try {
                int bonusNumber = inputBonusNumber();

                return new WinningNumber(winningNumbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private Set<Integer> inputWinningNumber() {
        while (true) {
            System.out.println("당첨 번호를 입력해 주세요.");
            String winningNumbers = Console.readLine().trim();
            try {
                Set<Integer> numbers = ParseAny.parseSet(winningNumbers);
                LottoValidator.validateWinningNumbers(numbers);

                return numbers;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int inputBonusNumber() {
        while (true) {
            System.out.println("보너스 번호를 입력해 주세요.");
            try {
                return ParseAny.parseInt(Console.readLine().trim());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
