package lotto.exception;

import static lotto.constant.LottoConstants.PRICE_UNIT;

public class PriceNotUnitException extends BaseException {
    private static final String MESSAGE = String.format("구입 금액은 %,d원 단위여야 합니다.", PRICE_UNIT);

    public PriceNotUnitException() {
        super(MESSAGE);
    }
}
