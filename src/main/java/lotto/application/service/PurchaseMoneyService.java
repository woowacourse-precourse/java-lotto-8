package lotto.application.service;

import lotto.application.port.inbound.PurchaseMoneyUseCase;
import lotto.application.port.outbound.Provider;
import lotto.domain.common.Money;
import lotto.domain.common.PurchaseMoney;

import java.math.BigDecimal;

public class PurchaseMoneyService implements PurchaseMoneyUseCase {
    private final Provider<PurchaseMoney> provider;

    public PurchaseMoneyService(Provider<PurchaseMoney> provider) {
        this.provider = provider;
    }

    @Override
    public void registerPurchaseMoney(long money) {
        PurchaseMoney purchaseMoney = new PurchaseMoney(createMoney(money));
        provider.save(purchaseMoney);
    }

    @Override
    public long calculatePurchaseAbleLottoCount() {
        PurchaseMoney purchaseMoney = get();
        return purchaseMoney.purchaseAbleLottoTicketCount();
    }

    @Override
    public BigDecimal calculateProfit(Money money) {
        PurchaseMoney purchaseMoney = get();
        return purchaseMoney.calculateProfit(money).value();
    }

    private PurchaseMoney get() {
        return provider.get();
    }

    private Money createMoney(long money) {
        BigDecimal moneyValue = BigDecimal.valueOf(money);
        return Money.from(moneyValue);
    }
}
