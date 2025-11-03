package lotto.domain.common;

import lotto.domain.exception.common.MinimumMoneyException;
import lotto.domain.exception.common.PurChaseLimitException;
import lotto.domain.exception.common.RemainMoneyException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


class PurchaseMoneyTest {
    private static PurchaseMoney createPurchaseMoney(long money) {
        return new PurchaseMoney(Money.from(money));
    }

    @Test
    @DisplayName("수익률 계산")
    void 수익률_계산_테스트() {
        // give
        PurchaseMoney purchaseMoney = createPurchaseMoney(8000L);
        Money profit = Money.from(5000L);
        Money zero = Money.zero();

        // when
        Money calculateProfit = purchaseMoney.calculateProfit(profit);
        Money calculateDamage = purchaseMoney.calculateProfit(zero);

        // then
        assertThat(calculateProfit.value().compareTo(BigDecimal.valueOf(62.5)) == 0).isTrue();
        assertThat(calculateDamage).isEqualTo(Money.zero());
    }

    @ParameterizedTest
    @DisplayName("구입 가능 티켓 개수")
    @ValueSource(longs = {1000, 5000, 10000})
    void 구입_가능_티켓_개수(long n) {
        // give
        PurchaseMoney purchaseMoney = createPurchaseMoney(n);

        // when
        Quantity purchaseAbleLottoTicketCount = purchaseMoney.purchaseAbleLottoTicketCount();

        // then
        assertThat(purchaseAbleLottoTicketCount).isEqualTo(Quantity.from(n / 1000L));

    }

    @ParameterizedTest
    @DisplayName("1000원 단위로 안 나누어질 경우 예외 처리")
    @ValueSource(longs = {1234, 4567})
    void 티켓_가격_단위로_나누어지지_않을_경우_예외_테스트(long n) {
        assertThatThrownBy(() -> createPurchaseMoney(n))
                .isInstanceOf(RemainMoneyException.class);
    }

    @ParameterizedTest
    @DisplayName("1000원 단위로 나누어지는 경우")
    @ValueSource(longs = {1000, 4000, 14000})
    void 티켓_가격_단위로_나누어지는_경우_테스트(long n) {
        createPurchaseMoney(n);
    }

    @ParameterizedTest
    @DisplayName("최소 주문 금액 테스트")
    @ValueSource(longs = {-1000, 123, 456, 999})
    void 최소_주문_금액_테스트(long n) {
        assertThatThrownBy(() -> createPurchaseMoney(n))
                .isInstanceOf(MinimumMoneyException.class);
    }

    @ParameterizedTest
    @DisplayName("1인 최대 구매한도를 초과할 경우 예외")
    @ValueSource(longs = {10_1000, 10_2000, 110_000})
    void 최대_구매한도를_초과_할_경우(long n) {
        assertThatThrownBy(() -> createPurchaseMoney(n))
                .isInstanceOf(PurChaseLimitException.class);
    }

    @ParameterizedTest
    @DisplayName("1인 최대 구매한도를 초과하지 않을 경우 예외")
    @ValueSource(longs = {99_000, 100_000})
    void 최대_구매한도를_초과하지_않을_경우(long n) {
        createPurchaseMoney(n);
    }
}
