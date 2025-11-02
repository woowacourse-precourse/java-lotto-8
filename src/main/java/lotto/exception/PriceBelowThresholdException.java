package lotto.exception;

import static lotto.constant.LottoConstants.PRICE_UNIT;

public class PriceBelowThresholdException extends BaseException {
    private static final String MESSAGE = String.format("구입 금액은 %,d원 이상이어야 합니다.", PRICE_UNIT);

    public PriceBelowThresholdException() {
        super(MESSAGE);
    }
}
