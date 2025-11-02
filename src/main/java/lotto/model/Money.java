package lotto.model;

import java.math.BigDecimal;
import lotto.exception.LottoErrorType;

public class Money {
    private final int money;

    public Money(int money) {
        validateMoney(money);
        this.money = money;
    }

    private void validateMoney(int money) {
        validatePositive(money);
        validateUnit(money);
    }

    private void validatePositive(int money) {
        if (money > 0) {
            return;
        }
        throw LottoErrorType.MONEY_INVALID_VALUE.makeException();

    }

    private void validateUnit(int money) {
        if (money % 1_000 == 0) {
            return;
        }
        throw LottoErrorType.MONEY_INVALID_VALUE.makeException();
    }

    public Cash toCash() {
        return new Cash(this.money);
    }

    public BigDecimal toBigDecimal() {
        return new BigDecimal(this.money);
    }
}