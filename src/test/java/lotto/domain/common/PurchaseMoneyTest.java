package lotto.domain.common;

import lotto.interfaces.adapter.outbound.ErrorMessages;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


class PurchaseMoneyTest {
    private static PurchaseMoney createPurchaseMoney(long money) {
        return new PurchaseMoney(Money.from(BigDecimal.valueOf(money)));
    }

    @Test
    @DisplayName("수익률 계산")
    void 수익률_계산_테스트() {
        // give
        PurchaseMoney purchaseMoney = createPurchaseMoney(8000);
        Money profit = Money.from(new BigDecimal(5000));
        Money zero = Money.zero();
        System.out.println(purchaseMoney.purchaseAbleLottoTicketCount());

        // when
        Money calculateProfit = purchaseMoney.calculateProfit(profit);
        Money calculateDamage = purchaseMoney.calculateProfit(zero);

        // then
        assertThat(calculateProfit).isEqualTo(Money.from(BigDecimal.valueOf(62.5)));
        assertThat(calculateDamage).isEqualTo(Money.zero());
    }
    @ParameterizedTest
    @DisplayName("구입 가능 티켓 개수")
    @ValueSource(longs = {1000, 5000, 10000})
    void 구입_가능_티켓_개수(long n) {
        // give
        PurchaseMoney purchaseMoney = createPurchaseMoney(n);

        // when
        long purchaseAbleLottoTicketCount = purchaseMoney.purchaseAbleLottoTicketCount();

        // then
        assertThat(purchaseAbleLottoTicketCount).isEqualTo(n / 1000);

    }

    @ParameterizedTest
    @DisplayName("1000원 단위로 안 나누어질 경우 예외 처리")
    @ValueSource(longs = {1234, 4567})
    void 티켓_가격_단위로_나누어지지_않을_경우_예외_테스트(long n) {
        assertThatThrownBy(() -> createPurchaseMoney(n))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.PURCHASE_MONEY_REMAIN_MESSAGE.formatObject());
    }

    @ParameterizedTest
    @DisplayName("1000원 단위로 나누어지는 경우")
    @ValueSource(longs = {1000, 4000, 14000})
    void 티켓_가격_단위로_나누어지는_경우_테스트(long n) {
        createPurchaseMoney(n);
        new PurchaseMoney(Money.from(BigDecimal.valueOf(1000.00)));
    }

    @ParameterizedTest
    @DisplayName("최소 주문 금액 테스트")
    @ValueSource(longs = {-1000, 123, 456, 999})
    void 최소_주문_금액_테스트(long n) {
        assertThatThrownBy(() -> createPurchaseMoney(n))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.PURCHASE_MONEY_MINIMUM_MESSAGE.formatObject());
    }


}
