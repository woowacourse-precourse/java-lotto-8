package lotto.application.port.inbound;

import lotto.domain.common.Money;
import java.math.BigDecimal;

public interface PurchaseMoneyUseCase {
    void registerPurchaseMoney(long money);
    long calculatePurchaseAbleLottoCount();
    BigDecimal calculateProfit(Money money);

}
