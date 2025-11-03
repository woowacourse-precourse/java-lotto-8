package lotto.domain;

import lotto.exception.ExceptionMessage;
import lotto.exception.LottoException;

public class PurchaseAmount {
    private int value;

    public PurchaseAmount(String value) {
        validateNotBlank(value);
        int purchaseAmount = convertToInt(value);
        validateDivisibleByThousand(purchaseAmount);
        this.value = purchaseAmount;
    }

    private void validateNotBlank(String value) {
        if (value == null || value.isBlank()) {
            throw new LottoException(ExceptionMessage.PURCHASE_AMOUNT_REQUIRED);
        }
    }

    private int convertToInt(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new LottoException(ExceptionMessage.PURCHASE_AMOUNT_IS_NOT_INTEGER);
        }
    }

    private void validateDivisibleByThousand(int value) {
        if (value % 1000 != 0)
            throw new LottoException(ExceptionMessage.PURCHASE_AMOUNT_UNIT_IS_NOT_THOUSANDS);
    }

    public int getLottoCount(int lottoPrice) {
        return this.value / lottoPrice;
    }

    public int getValue() { return value; }
}
