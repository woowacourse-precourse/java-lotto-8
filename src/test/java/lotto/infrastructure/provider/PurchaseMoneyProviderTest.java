package lotto.infrastructure.provider;

import lotto.application.port.outbound.Provider;
import lotto.domain.common.Money;
import lotto.domain.common.PurchaseMoney;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PurchaseMoneyProviderTest {
    private Provider<PurchaseMoney> purchaseMoneyProvider;

    @BeforeEach
    void init() {
        purchaseMoneyProvider = new PurchaseMoneyProvider();
    }

    @Test
    @DisplayName("저장 및 조회 테스트")
    void 저장_및_조회_테스트() {
        // give
        PurchaseMoney purchaseMoney = new PurchaseMoney(Money.from(10_000));
        purchaseMoneyProvider.save(purchaseMoney);

        // when
        PurchaseMoney actual = purchaseMoneyProvider.getOrElseThrow();

        // then
        assertThat(actual).isNotNull();
        assertThat(actual).isEqualTo(purchaseMoney);
    }


    @Test
    @DisplayName("중복 저장 및 조회 테스트")
    void 중복_저장_및_조회_테스트() {
        // give
        PurchaseMoney original = new PurchaseMoney(Money.from(10_000));
        purchaseMoneyProvider.save(original);
        PurchaseMoney cover = new PurchaseMoney(Money.from(10_000));
        purchaseMoneyProvider.save(cover);

        // when
        PurchaseMoney actual = purchaseMoneyProvider.getOrElseThrow();

        // then
        assertThat(actual).isNotNull();
        assertThat(actual).isEqualTo(cover);
    }

}
