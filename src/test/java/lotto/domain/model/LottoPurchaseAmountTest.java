package lotto.domain.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.util.ErrorMessage;
import lotto.util.LottoConstants;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoPurchaseAmountTest {

    @DisplayName("구입 금액이 0 또는 최소 금액 미만이면 예외 발생")
    @Test
    void createPurchaseAmount_lessThanMinimum() {
        assertThatThrownBy(() -> new LottoPurchaseAmount(0L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_ZERO_AMOUNT.getMessage());

        assertThatThrownBy(() -> new LottoPurchaseAmount(LottoConstants.ONE_LOTTO_PRICE - 1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_PURCHASE_MINIMUM.getMessage());
    }

    @DisplayName("divide()는 금액을 주어진 가격으로 나눈 몫을 반환한다")
    @Test
    void divideAmount() {
        LottoPurchaseAmount amount = new LottoPurchaseAmount(5000L);

        assertThat(amount.divide(1000L)).isEqualTo(5);
        assertThat(amount.divide(2000L)).isEqualTo(2);
    }

    @DisplayName("isLessThan()은 금액이 특정 가격보다 작은지 판단한다")
    @Test
    void isLessThan() {
        LottoPurchaseAmount amount = new LottoPurchaseAmount(3000L);

        assertThat(amount.isLessThan(5000L)).isTrue();
        assertThat(amount.isLessThan(1000L)).isFalse();
    }

    @DisplayName("isNotDivisibleBy()는 금액이 특정 단위로 나누어떨어지지 않으면 true를 반환한다")
    @Test
    void isNotDivisibleBy() {
        LottoPurchaseAmount amount = new LottoPurchaseAmount(5500L);

        assertThat(amount.isNotDivisibleBy(1000L)).isTrue();  // 5500 % 1000 = 500
        assertThat(amount.isNotDivisibleBy(500L)).isFalse();  // 5500 % 500 = 0
    }
}
