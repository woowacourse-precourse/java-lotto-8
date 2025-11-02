package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.PurchaseAmount;

public class InputView {

    private static final String INPUT_PURCHASE_AMOUNT_MESSAGE = "구입금액을 입력해 주세요.";
    private static final String ERROR_PREFIX = "[ERROR] ";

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

    private void printError(Exception e) {
        System.out.println(ERROR_PREFIX + e.getMessage());
    }
}
