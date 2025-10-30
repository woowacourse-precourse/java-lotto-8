package lotto.view;

import camp.nextstep.edu.missionutils.Console;

import static lotto.enums.ErrorMessages.*;

public class InputView {

    private static final Long UNIT = 1_000L;

    public InputView() {
    }

    public long getPurchaseAmount() {
        String rawAmount = readLine();
        return validateAmountUnit(
                validateAmountRange(
                        parseLong(rawAmount)
                )
        );
    }

    public long parseLong(String rawAmount) {
        try {
            return Long.parseLong(rawAmount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(PURCHASE_AMOUNT_NOT_NUMBER.getMessage());
        }
    }

    public long validateAmountRange(long amount) {
        if (amount < 0 || amount > 9_223_372_036_854_775_000L) {
            throw new IllegalArgumentException(PURCHASE_AMOUNT_RANGE_ERROR.getMessage());
        }
        return amount;
    }

    public long validateAmountUnit(long amount) {
        if (amount % UNIT != 0) {
            throw new IllegalArgumentException(UNITS_OF_LOTTO.getMessage());
        }
        return amount;
    }

    public String readLine() {
        return Console.readLine();
    }
}
