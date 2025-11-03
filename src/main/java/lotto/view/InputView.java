package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.PurchaseAmount;

public class InputView {
    private static final String PURCHASE_AMOUNT_PROMPT = "구입금액을 입력해 주세요.";

    private InputView() {
    }

    public static PurchaseAmount readPurchaseAmount() {
        while (true) {
            try {
                System.out.println(PURCHASE_AMOUNT_PROMPT);
                String input = Console.readLine();
                return new PurchaseAmount(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

