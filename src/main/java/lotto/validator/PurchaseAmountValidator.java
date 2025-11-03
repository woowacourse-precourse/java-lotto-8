package lotto.validator;

import static lotto.enums.ErrorMessages.*;

public class PurchaseAmountValidator {

    public static final Long UNIT = 1_000L;

    public static long parseLong(String rawAmount) {
        try {
            return Long.parseLong(rawAmount.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(PURCHASE_AMOUNT_NOT_NUMBER.getMessage());
        }
    }

    public static void validateAmountRange(String rawAmount) {
        String trimmed = rawAmount.trim();
        validateAmountIsNumeric(trimmed);
        validateAmountLength(trimmed);
    }

    private static void validateAmountIsNumeric(String trimmed) {
        boolean isNotNumeric = trimmed.isEmpty() || trimmed.chars().anyMatch(ch -> !Character.isDigit(ch));
        if (isNotNumeric) {
            throw new IllegalArgumentException(PURCHASE_AMOUNT_NOT_NUMBER.getMessage());
        }
    }


    private static void validateAmountLength(String trimmed) {
        if (trimmed.length() >= 10) {
            throw new IllegalArgumentException(PURCHASE_AMOUNT_RANGE_ERROR.getMessage());
        }
    }

    public static long validateAmountUnit(long amount) {
        if (amount % UNIT != 0) {
            throw new IllegalArgumentException(UNITS_OF_LOTTO.getMessage());
        }
        return amount;
    }

}
