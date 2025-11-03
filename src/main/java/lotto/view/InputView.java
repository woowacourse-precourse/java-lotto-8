package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.constants.ErrorMessages;
import lotto.constants.PricingConstants;
import lotto.view.parser.LottoInputParser;
import lotto.view.parser.NumberParser;
import org.junit.jupiter.params.ParameterizedTest;

import java.util.List;

public class InputView {

    private InputView() {}

    public static long readPurchaseAmount() {
        while (true) {
            try {
                OutputView.promptPurchaseAmount();
                String line = Console.readLine();
                long value = NumberParser.parseInt(line);
                validatePurchase(value);
                return value;
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    public static List<Integer> readWinningSix() {
        while (true) {
            try {
                OutputView.promptWinningNumbers();
                return LottoInputParser.parseSixNumbers(Console.readLine());
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    public static int readBonus() {
        while (true) {
            try {
                OutputView.promptBonusNumber();
                return NumberParser.parseInt(Console.readLine());
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    private static void validatePurchase(long value) {
        if (value <= 0 || value % PricingConstants.PRICE_PER_TICKET != 0) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_PURCHASE_UNIT);
        }
    }
}
