package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import lotto.exception.ErrorCode;

public class InputView {

    private static final String NUMBER_DELIMITER = ",";

    public int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        String input = Console.readLine();
        return parseInteger(input);
    }

    private int parseInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorCode.INVALID_NUMBER_FORMAT.getMessage());
        }
    }

    public List<Integer> readWinningNumbers() {
        System.out.println("\n당첨 번호를 입력해 주세요.");
        String input = Console.readLine();
        return validateNumbers(input);
    }

    private List<Integer> validateNumbers(String input) {
        String[] tokens = input.split(NUMBER_DELIMITER);
        return Arrays.stream(tokens)
                .map(String::trim)
                .map(this::parseInteger)
                .toList();
    }

    public int readBonusNumber() {
        System.out.println("\n보너스 번호를 입력해 주세요.");
        String input = Console.readLine();
        return parseInteger(input);
    }
}
