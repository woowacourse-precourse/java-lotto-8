package lotto.domain;

import static lotto.constant.ErrorMessage.INVALID_PURCHASE_AMOUNT;
import static lotto.constant.LottoPolicy.LOTTO_PRICE;

import lotto.util.NumberUtils;

public class PurchaseAmount {

    private final int value;

    private PurchaseAmount(int value) {
        this.value = value;
    }

    public static PurchaseAmount of(String input) {
        int num = NumberUtils.parsePositiveInt(input);
        validateAmount(num);
        return new PurchaseAmount(num);
    }

    public int getTicketCount() {
        return value / LOTTO_PRICE;
    }

    public int getValue() {
        return value;
    }

    private static void validateAmount(int value) {
        if (value % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(INVALID_PURCHASE_AMOUNT.getMessage(LOTTO_PRICE));
        }
    }
}
