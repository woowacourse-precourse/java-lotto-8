package lotto.domain.amount;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BuyAmountTest {

    @DisplayName("구입금액이 나누어 떨어지지 않는 경우 예외가 발생한다.")
    @Test
    void 구입금액이_나누어_떨어지지_않는_경우_예외가_발생한다() {
        assertThatThrownBy(() -> new BuyAmount(1001))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구입금액이 10만원 초과 하는 경우 예외가 발생한다.")
    @Test
    void 구입금액이_10만원_초과_하는_경우_예외가_발생한다() {
        assertThatThrownBy(() -> new BuyAmount(101000))
                .isInstanceOf(IllegalArgumentException.class);
    }
}