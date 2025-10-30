package lotto.infrastructure.provider;

import lotto.application.port.outbound.Provider;
import lotto.domain.common.Money;
import lotto.domain.common.PurchaseMoney;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

class PurchaseMoneyProviderTest {
    private static Provider<PurchaseMoney> purchaseMoneyProvider;

    @BeforeEach
    void init() {
        purchaseMoneyProvider = new PurchaseMoneyProvider();
    }

    @Test
    @DisplayName("저장 및 조회 테스트")
    void 저장_및_조회_테스트() {
        // give
        PurchaseMoney purchaseMoney = new PurchaseMoney(Money.from(BigDecimal.valueOf(10000)));

        // when
        purchaseMoneyProvider.save(purchaseMoney);

        // then
        Assertions.assertThat(purchaseMoneyProvider.get()).isEqualTo(purchaseMoney);

    }

}
