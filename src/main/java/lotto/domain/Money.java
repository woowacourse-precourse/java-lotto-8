package lotto.domain;

import java.math.BigDecimal;

public class Money {

    private final BigDecimal amount;

    public Money(Long amount) {
        validateMinimum(amount);
        validateThousandUnit(amount);
        this.amount = new BigDecimal(amount);
    }

    private void validateMinimum(Long amount) {
        if (amount < 1_000L) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 최소 1,000원 이상이어야 합니다");
        }
    }

    private void validateThousandUnit(Long amount) {
        if (amount % 1_000L != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 한다");
        }
    }
}
