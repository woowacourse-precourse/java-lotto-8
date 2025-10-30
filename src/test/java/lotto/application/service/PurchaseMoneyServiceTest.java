package lotto.application.service;

import lotto.application.port.inbound.PurchaseMoneyUseCase;
import lotto.application.port.outbound.Provider;
import lotto.domain.common.Money;
import lotto.domain.common.PurchaseMoney;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class PurchaseMoneyServiceTest {
    private Provider<PurchaseMoney> purchaseMoneyProvider;
    private PurchaseMoneyUseCase purchaseMoneyUseCase;

    @BeforeEach
    void init() {
        purchaseMoneyProvider = new MockitoPurChaseMoneyProvider();
        purchaseMoneyUseCase = new PurchaseMoneyService(purchaseMoneyProvider);
    }

    @Test
    @DisplayName("저장 및 조회 구매 가능 티켓 수량 테스트")
    void 저장_및_조회_구매_가능_티켓_수량_테스트() {
        // give
        purchaseMoneyUseCase.registerPurchaseMoney(3000);

        // when
        PurchaseMoney purchaseMoney = purchaseMoneyProvider.get();

        // then
        assertThat(purchaseMoney).isNotNull();
        assertThat(purchaseMoney.purchaseAbleLottoTicketCount()).isEqualTo(3);
    }

    @Test
    @DisplayName("수익률 테스트")
    void 수익률_테스트() {
        // give
        purchaseMoneyUseCase.registerPurchaseMoney(8000);

        // when
        BigDecimal profit = purchaseMoneyUseCase.calculateProfit(Money.from(BigDecimal.valueOf(5000)));

        // then
        assertThat(profit).isNotNull();
        assertThat(profit.compareTo(BigDecimal.valueOf(62.5)) == 0).isTrue();
    }

    private static final class MockitoPurChaseMoneyProvider implements Provider<PurchaseMoney> {
        private PurchaseMoney purchaseMoney;

        @Override
        public void save(PurchaseMoney purchaseMoney) {
            this.purchaseMoney = purchaseMoney;
        }

        @Override
        public PurchaseMoney get() {
            return purchaseMoney;
        }
    }
}
