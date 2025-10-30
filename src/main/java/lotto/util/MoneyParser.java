package lotto.util;

import lotto.common.exception.ErrorMessage;
import lotto.model.Money;

public class MoneyParser {
    private static final String DELIMITER = ",";
    private static final String EMPTY = "";


    public static Money parse(final String raw) {
        if (raw == null) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PURCHASE_AMOUNT_FORMAT.message());
        }

        String normalized = raw.trim().replace(DELIMITER, EMPTY);

        if (normalized.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PURCHASE_AMOUNT_FORMAT.message());
        }

        long value = Long.parseLong(normalized);
        return new Money(value);
    }

    private MoneyParser() {
    }
}
