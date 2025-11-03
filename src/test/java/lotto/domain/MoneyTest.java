package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class MoneyTest {

    @DisplayName("정상 금액으로 Money 생성한다")
    @Test
    void 정상_금액_생성() {
        assertThatCode(() -> new Money(5000))
                .doesNotThrowAnyException();
    }

    @DisplayName("천원 미만 금액 예외 발생한다")
    @Test
    void 천원_미만_예외() {
        assertThatThrownBy(() -> new Money(500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("천원 단위가 아니면 예외 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {1500, 2300, 1234})
    void 천원_단위_아니면_예외(int amount) {
        assertThatThrownBy(() -> new Money(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("로또는 천원당 한개로 계산한다")
    @Test
    void 로또_개수_계산() {
        Money money = new Money(5000);
        assertThat(money.calculateLottoCount()).isEqualTo(5);
    }

    @DisplayName("음수 금액 예외 발생한다")
    @Test
    void 음수_금액_예외() {
        assertThatThrownBy(() -> new Money(-1000))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}