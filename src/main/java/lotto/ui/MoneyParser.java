package lotto.ui;

import lotto.domain.model.LottoPurchaseAmount;
import lotto.util.ErrorMessage;

public class MoneyParser {

    public static LottoPurchaseAmount parse(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.EMPTY_INPUT.getMessage());
        }
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException(ErrorMessage.NOT_NUMBER.getMessage());
        }

        long amount = Long.parseLong(input);
        return new LottoPurchaseAmount(amount);
    }
}
