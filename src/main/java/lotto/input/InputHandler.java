package lotto.input;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.PurchaseAmount;
import lotto.exception.ErrorMessage;

public class InputHandler {
    private static final String PURCHASE_AMOUNT_PROMPT = "구입금액을 입력해 주세요.";

    public PurchaseAmount readPurchaseAmount() {
        System.out.println(PURCHASE_AMOUNT_PROMPT);
        return requestPurchaseAmount();
    }

    private PurchaseAmount requestPurchaseAmount() {
        try {
            return PurchaseAmount.from(parseToInteger(Console.readLine()));
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
            return requestPurchaseAmount();
        }
    }

    Integer parseToInteger(String input) {
        validateIsNotNull(input);
        validateIsNotEmpty(input);
        return parseInteger(input);
    }

    private void validateIsNotNull(String input) {
        if (input == null) {
            throw new IllegalArgumentException(ErrorMessage.MONEY_NOT_NUMBER.message());
        }
    }

    private void validateIsNotEmpty(String input) {
        if (input.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.MONEY_NOT_NUMBER.message());
        }
    }

    private Integer parseInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(ErrorMessage.MONEY_NOT_NUMBER.message());
        }
    }

}

