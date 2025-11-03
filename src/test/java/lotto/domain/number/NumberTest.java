package lotto.domain.number;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import lotto.constant.ErrorMessage;
import lotto.domain.lotto.LottoAttribute;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class NumberTest {
    @Test
    @DisplayName("같은 값이면 서로 다른 객체여도 동등하다")
    void equalsByValue() {
        Number n1 = new Number(7);
        Number n2 = new Number(7);
        assertThat(n1).isEqualTo(n2);
        assertThat(n1.equals(n2)).isTrue();
    }

    @Test
    @DisplayName("다른 값이면 동등하지 않다")
    void notEqualsDifferentValue() {
        Number n1 = new Number(7);
        Number n2 = new Number(8);
        assertThat(n1).isNotEqualTo(n2);
    }

    @Test
    @DisplayName("최솟값과 최댓값은 허용된다")
    void boundaryInclusive() {
        int min = LottoAttribute.MIN.getValue();
        int max = LottoAttribute.MAX.getValue();
        assertDoesNotThrow(() -> {
            new Number(min);
        }, "최솟값에서는 예외가 발생하지 않아야 합니다.");

        assertDoesNotThrow(() -> {
            new Number(max);
        }, "최댓값에서는 예외가 발생하지 않아야 합니다.");

        assertThat(new Number(min).value()).isEqualTo(min);
        assertThat(new Number(max).value()).isEqualTo(max);
    }

    @Test
    @DisplayName("최솟값 미만과 최댓값 초과는 예외가 발생한다.")
    void boundaryExclusiveThrows() {
        int min = LottoAttribute.MIN.getValue();
        assertThatThrownBy(() -> new Number(min - 1))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining(ErrorMessage.ERROR_PRE_MESSAGE);

        int max = LottoAttribute.MAX.getValue();
        assertThatThrownBy(() -> new Number(max + 1))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining(ErrorMessage.ERROR_PRE_MESSAGE);
    }
}
