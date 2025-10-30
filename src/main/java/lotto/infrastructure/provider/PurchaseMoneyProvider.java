package lotto.infrastructure.provider;

import lotto.application.port.outbound.Provider;
import lotto.domain.common.PurchaseMoney;

public class PurchaseMoneyProvider implements Provider<PurchaseMoney> {
    private PurchaseMoney purchaseMoney;
    public void save(PurchaseMoney purchaseMoney) {
        this.purchaseMoney = purchaseMoney;
    }
    public PurchaseMoney get() {
        return purchaseMoney;
    }
}
