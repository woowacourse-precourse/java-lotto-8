package lotto.domain.common;


import lotto.interfaces.adapter.outbound.ErrorMessages;

import java.math.BigDecimal;

public class PurchaseMoney {
    private static final Money FIXED_PROFIT_PERCENTAGE = Money.from(new BigDecimal("100"));
    private static final Money FIXED_TICKET_PRICE = Money.from(new BigDecimal("1000"));
    private final Money money;

    public PurchaseMoney(Money money) {
        minimumMoneyValidate(money);
        remainValidate(money);
        this.money = money;
    }

    public Money calculateProfit(Money profit) {
        return profit.div(this.money).mul(FIXED_PROFIT_PERCENTAGE);
    }

    public long purchaseAbleLottoTicketCount() {
        return money.div(FIXED_TICKET_PRICE).longValue();
    }

    private boolean isRemain(Money money) {
        return !money.mod(FIXED_TICKET_PRICE).equals(Money.zero());
    }

    private void remainValidate(Money money) {
        if (isRemain(money)) {
            throw new IllegalArgumentException(ErrorMessages.PURCHASE_MONEY_REMAIN_MESSAGE.formatObject());
        }
    }

    private void minimumMoneyValidate(Money money) {
        if (money.lt(FIXED_TICKET_PRICE)) {
            throw new IllegalArgumentException(ErrorMessages.PURCHASE_MONEY_MINIMUM_MESSAGE.formatObject());
        }
    }
}
