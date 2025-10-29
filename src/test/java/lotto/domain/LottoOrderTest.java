package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatNoException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoOrderTest {

    @DisplayName("구입 금액은 1000원으로 나누어 떨어지지 않으면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {1001, 3003, 9009, 102001})
    void 구입_금액_1000원으로_나누어_떨어지지_않으면_예외(Integer purchaseAmount) {
        assertThatThrownBy(() -> new LottoOrder(purchaseAmount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 구입 금액은 1000원으로 나누어 떨어져야 합니다.");
    }

    @DisplayName("구입 금액이 1000원으로 나누어 떨어지면 구입이 가능하다")
    @ParameterizedTest
    @ValueSource(ints = {1000, 3000, 9000, 102000})
    void 구입_금액_1000원_나누어_떨어지면_구입_가능(Integer purchaseAmount) {
        assertThatNoException()
                .isThrownBy(() -> new LottoOrder(purchaseAmount));
    }
}
