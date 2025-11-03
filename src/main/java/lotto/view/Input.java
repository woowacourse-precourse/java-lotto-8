package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.PurchaseAmount;
import lotto.util.Parser;

public class Input {
    private static final String PROMPT_PURCHASE_AMOUNT = "구입금액을 입력해 주세요.";
    private static final String PROMPT_WINNING_NUMBERS = "\n당첨 번호를 입력해 주세요.";
    private static final String PROMPT_BONUS_NUMBER = "\n보너스 번호를 입력해 주세요.";

    private Input() {}

    public static PurchaseAmount readValidPurchaseAmount() {
        while (true) {
            try {
                String userInput = readPurchaseAmount();
                int rawAmount = Parser.parseInteger(userInput);
                return PurchaseAmount.from(rawAmount);
            } catch (IllegalArgumentException e) {
                Output.printErrorMessage(e.getMessage());
            }
        }
    }

    public static Lotto readValidWinningNumbers() {
        while (true) {
            try {
                String userInput = readWinningNumbers();
                List<Integer> numbers = Parser.parseNumbers(userInput);
                return new Lotto(numbers);
            } catch (IllegalArgumentException e) {
                Output.printErrorMessage(e.getMessage());
            }
        }
    }

    public static BonusNumber readValidBonusNumber() {
        while (true) {
            try {
                String userInput = readBonusNumber();
                int number = Parser.parseInteger(userInput);
                return new BonusNumber(number);
            } catch (IllegalArgumentException e) {
                Output.printErrorMessage(e.getMessage());
            }
        }
    }

    public static String readPurchaseAmount() {
        System.out.println(PROMPT_PURCHASE_AMOUNT);
        return Console.readLine();
    }

    public static String readWinningNumbers() {
        System.out.println(PROMPT_WINNING_NUMBERS);
        return Console.readLine();
    }

    public static String readBonusNumber() {
        System.out.println(PROMPT_BONUS_NUMBER);
        return Console.readLine();
    }
}