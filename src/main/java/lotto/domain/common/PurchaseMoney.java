package lotto.domain.common;


import lotto.interfaces.adapter.outbound.ErrorMessages;

import java.math.BigDecimal;

public class PurchaseMoney {
    private static final BigDecimal FIXED_PERCENTAGE = new BigDecimal(100);
    private static final BigDecimal FIXED_TICKET_PRICE = new BigDecimal(1000);
    private static final Money PROFIT_PERCENTAGE = Money.from(FIXED_PERCENTAGE);
    private static final Money TICKET_PRICE = Money.from(FIXED_TICKET_PRICE);
    private final Money money;

    public PurchaseMoney(Money money) {
        minimumMoneyValidate(money);
        remainValidate(money);
        this.money = money;
    }

    public Money calculateProfit(Money profit) {
        return profit.div(this.money).mul(PROFIT_PERCENTAGE);
    }

    private boolean isRemain(Money money) {
        return !money.mod(TICKET_PRICE).equals(Money.zero());
    }

    private void remainValidate(Money money) {
        if (isRemain(money)) {
            throw new IllegalArgumentException(ErrorMessages.PURCHASE_MONEY_VALIDATE.formatObject());
        }
    }
    private void minimumMoneyValidate(Money money) {
        if (money.lt(TICKET_PRICE)) {
            throw new IllegalArgumentException(ErrorMessages.PURCHASE_MINIMUM_MONEY_VALIDATE.formatObject());
        }
    }
}
