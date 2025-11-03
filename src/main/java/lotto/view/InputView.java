package lotto.view;

import lotto.config.constants.LottoConstants;
import lotto.config.constants.InputMessage;
import lotto.config.constants.ErrorMessage;
import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class InputView {

    private InputView() {};

    public static int inputPurchaseAmount() {
        System.out.print(InputMessage.INPUT_PURCHASE_AMOUNT);
        String input = Console.readLine();

        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.ERROR_NOT_A_NUMBER);
        }
    }

    public static List<Integer> inputWinningNumbers() {
        System.out.print(InputMessage.INPUT_WINNING_NUMBERS);
        String input = Console.readLine();
        String[] tokens = input.split(LottoConstants.DELIMITER);

        List<Integer> numbers = new java.util.ArrayList<>();
        for (String token : tokens) {
            String trimmedToken = token.trim();
            try {
                int number = Integer.parseInt(trimmedToken);
                numbers.add(number);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.ERROR_INVALID_WINNING_NUMBERS_FORMAT);
            }
        }
        return numbers;
    }

    public static int inputBonusNumber() {
        System.out.print(InputMessage.INPUT_BONUS_NUMBER);
        String input = Console.readLine();

        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.ERROR_NOT_A_NUMBER);
        }
    }
}
