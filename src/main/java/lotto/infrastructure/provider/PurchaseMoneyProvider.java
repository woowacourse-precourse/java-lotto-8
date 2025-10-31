package lotto.infrastructure.provider;

import lotto.application.port.outbound.Provider;
import lotto.domain.common.PurchaseMoney;

import java.util.Optional;

public class PurchaseMoneyProvider implements Provider<PurchaseMoney> {
    private PurchaseMoney purchaseMoney;
    public void save(PurchaseMoney purchaseMoney) {
        this.purchaseMoney = purchaseMoney;
    }
    public Optional<PurchaseMoney> get() {
        return Optional.ofNullable(purchaseMoney);
    }
}
