package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import lotto.domain.Money;
import lotto.domain.WinningNumber;
import lotto.domain.constant.Messages;
import lotto.util.ParseAny;
import lotto.validator.LottoValidator;

public class InputView {
    public Money inputMoney() {
        System.out.println(Messages.INPUT_MONEY);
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
            System.out.println(Messages.INPUT_WINNING_NUMBERS);
            String winningNumbers = Console.readLine().trim();
            try {
                List<Integer> numbers = ParseAny.parseWinningNumbers(winningNumbers);
                LottoValidator.validateWinningNumbers(numbers);

                return new TreeSet<>(numbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int inputBonusNumber() {
        while (true) {
            System.out.println(Messages.INPUT_BONUS_NUMBER);
            try {
                return ParseAny.parseBonusNumber(Console.readLine().trim());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
