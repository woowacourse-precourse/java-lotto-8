package lotto.domain;

import static lotto.constant.LottoConstants.LOTTO_PRICE;
import static lotto.constant.Message.Error.Money.INVALID_AMOUNT;
import static lotto.constant.Message.Error.Money.INVALID_UNIT;

/**
 * 로또 구입 금액을 표현하는 도메인 객체
 */
public class Money {

    private final int amount;

    public Money(int amount) {
        validatePositive(amount);
        validateUnit(amount);
        this.amount = amount;
    }

    private void validatePositive(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(INVALID_AMOUNT);
        }
    }

    private void validateUnit(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(INVALID_UNIT);
        }
    }

    public int calculateLottoCount() {
        return amount / LOTTO_PRICE;
    }

    public int value() {
        return amount;
    }
}
