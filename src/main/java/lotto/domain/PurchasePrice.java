package lotto.domain;

import static lotto.exception.ErrorMessageConstants.INVALID_LOTTO_PRICE_RANGE;
import static lotto.exception.ErrorMessageConstants.INVALID_LOTTO_PRICE_UNIT;

public class PurchasePrice {

    private static final int PRICE_RANGE_MIN = 1_000;
    private static final int PRICE_RANGE_MAX = 50_000;
    private static final int PRICE_UNIT = 1_000;

    private final int value;

    private PurchasePrice(int value) {
        this.value = value;
    }

    public static PurchasePrice of(int value) {
        validatePriceRange(value);
        validatePriceUnit(value);
        return new PurchasePrice(value);
    }

    private static void validatePriceRange(int value) {

        if (value < PRICE_RANGE_MIN || value > PRICE_RANGE_MAX) {
            throw new IllegalArgumentException(INVALID_LOTTO_PRICE_RANGE);
        }
    }

    private static void validatePriceUnit(int value) {
        if (value % PRICE_UNIT != 0) {
            throw new IllegalArgumentException(INVALID_LOTTO_PRICE_UNIT);
        }
    }

    public int calculateLottoCount() {
        return value / PRICE_UNIT;
    }

    public int getValue() {
        return value;
    }

    public static int getPriceRangeMin() {
        return PRICE_RANGE_MIN;
    }

    public static int getPriceRangeMax() {
        return PRICE_RANGE_MAX;
    }

    public static int getPriceUnit() {
        return PRICE_UNIT;
    }
}
