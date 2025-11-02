package lotto.model.parser;

import static lotto.constant.LottoConstants.PRICE_UNIT;

import lotto.exception.NotNumberException;
import lotto.exception.PriceBelowThresholdException;
import lotto.exception.PriceNotUnitException;

public class PurchasePriceParser {
    public static int parse(String input) {
        int price = parseInteger(input);
        validate(price);
        return price;
    }

    private static int parseInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new NotNumberException();
        }
    }

    private static void validate(int price) {
        if (price < PRICE_UNIT) {
            throw new PriceBelowThresholdException();
        }
        if (price % PRICE_UNIT != 0) {
            throw new PriceNotUnitException();
        }
    }
}
