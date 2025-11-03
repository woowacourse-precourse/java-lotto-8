package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PurchaseAmountTest {
    @Test
    @DisplayName("구입 금액이 1,000원 미만이면 예외가 발생한다")
    void purchase_amount_less_than_minimum() {
        assertThatThrownBy(() -> new PurchaseAmount(500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    @DisplayName("구입 금액이 1,000원으로 나누어떨어지지 않으면 예외가 발생한다")
    void purchase_amount_not_divisible() {
        assertThatThrownBy(() -> new PurchaseAmount(1500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    @DisplayName("구입 금액이 1,000원으로 나누어떨어지지 않으면 예외가 발생한다 - 2")
    void purchase_amount_not_divisible_2() {
        assertThatThrownBy(() -> new PurchaseAmount(2100))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}

