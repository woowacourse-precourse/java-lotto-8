package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import lotto.exception.ExceptionMessage;
import lotto.util.Parser;

public final class InputView {

    private static final String NEW_LINE = System.lineSeparator();
    private static final String WINNING_NUMBER_DELIMITER = ",";

    private InputView() {
    }

    public static int readPurchaseAmount() {
        showMessage("구입금액을 입력해 주세요.");
        String input = readLine();
        return Parser.parseToInt(input);
    }

    public static List<Integer> readWinningNumbers() {
        showMessage(NEW_LINE + "당첨 번호를 입력해 주세요.");
        String input = readLine();
        List<String> winningNumbers = Parser.parseByDelimiter(input, WINNING_NUMBER_DELIMITER);
        return winningNumbers.stream()
                .map(Parser::parseToInt)
                .toList();
    }

    public static int readBonusNumber() {
        showMessage(NEW_LINE + "보너스 번호를 입력해 주세요.");
        String input = readLine();
        return Parser.parseToInt(input);
    }

    private static void showMessage(String message) {
        System.out.println(message);
    }

    private static String readLine() {
        String input = Console.readLine().strip();
        validateInput(input);
        return input;
    }

    private static void validateInput(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(ExceptionMessage.BLANK_INPUT.getMessage());
        }
    }
}
