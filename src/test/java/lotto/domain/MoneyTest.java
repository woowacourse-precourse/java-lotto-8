package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class MoneyTest {

    @DisplayName("금액이 양수가 아닌 값이 입력되면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {-1000, 0})
    void 금액이_양수가_아닌_값이_입력되면_예외가_발생한다(int money) {
        assertThatThrownBy(() -> new Money(money))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("금액이 1000으로 나누어 떨어지지 않으면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {1111, 300001, 2999})
    void 금액이_나누어_떨어지지_않으면_예외가_발생한다(int money) {
        assertThatThrownBy(() -> new Money(money))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
