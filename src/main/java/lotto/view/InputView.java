package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.PurchaseAmount;

import java.util.List;

public class InputView {

    private static final String INPUT_PURCHASE_AMOUNT_MESSAGE = "구입금액을 입력해 주세요.";
    private static final String INPUT_WINNING_NUMBERS_MESSAGE = "\n당첨 번호를 입력해 주세요.";
    private static final String INPUT_BONUS_NUMBER_MESSAGE = "\n보너스 번호를 입력해 주세요.";

    private static final String ERROR_PREFIX = "[ERROR] ";
    private static final String NOT_NUMBER_ERROR = "[ERROR] 보너스 번호는 숫자여야 합니다.";

    public PurchaseAmount getPurchaseAmount() {
        System.out.println(INPUT_PURCHASE_AMOUNT_MESSAGE);
        while (true) {
            try {
                String input = Console.readLine();
                return new PurchaseAmount(input);
            } catch (IllegalArgumentException e) {
                printError(e);
            }
        }
    }

    public List<Integer> getWinningNumbers() {
        System.out.println(INPUT_WINNING_NUMBERS_MESSAGE);
        while (true) {
            try {
                String input = Console.readLine();
                return LottoParser.parseWinningNumbers(input);
            } catch (IllegalArgumentException e) {
                printError(e);
            }
        }
    }

    public int getBonusNumber() {
        System.out.println(INPUT_BONUS_NUMBER_MESSAGE);
        while (true) {
            try {
                String input = Console.readLine();
                return parseBonusNumber(input);
            } catch (IllegalArgumentException e) {
                printError(e);
            }
        }
    }

    private int parseBonusNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NOT_NUMBER_ERROR);
        }
    }

    private void printError(Exception e) {
        System.out.println(ERROR_PREFIX + e.getMessage());
    }
}
