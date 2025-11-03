package lotto.domain.common;

import lotto.domain.exception.common.MinimumMoneyException;
import lotto.domain.exception.common.PurChaseLimitException;
import lotto.domain.exception.common.RemainMoneyException;

public class PurchaseMoney {
    private static final Money PURCHASE_LOTTO_LIMIT_POLICY = Money.from(100_000L);
    private static final Money FIXED_PROFIT_PERCENTAGE = Money.from(100L);
    private static final Money FIXED_TICKET_PRICE = Money.from(1_000L);
    private final Money money;

    public PurchaseMoney(Money money) {
        validateMinimumMoney(money);
        validateRemainMoney(money);
        validatePurchaseLimitException(money);
        this.money = money;
    }

    public Money calculateProfit(Money profit) {
        return profit.div(this.money).mul(FIXED_PROFIT_PERCENTAGE);
    }

    public Quantity purchaseAbleLottoTicketCount() {
        Money divideMoney = money.div(FIXED_TICKET_PRICE);
        return Quantity.from(divideMoney.longValue());
    }

    private boolean isRemain(Money money) {
        return !money.mod(FIXED_TICKET_PRICE).equals(Money.zero());
    }

    private void validateRemainMoney(Money money) {
        if (isRemain(money)) {
            throw new RemainMoneyException(String.valueOf(money.longValue()));
        }
    }

    private void validateMinimumMoney(Money money) {
        if (money.lt(FIXED_TICKET_PRICE)) {
            throw new MinimumMoneyException(String.valueOf(money.longValue()));
        }
    }
    private void validatePurchaseLimitException(Money money) {
        if (money.gt(PURCHASE_LOTTO_LIMIT_POLICY)) {
            throw new PurChaseLimitException(money.value());
        }
    }
}
