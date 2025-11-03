package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class MoneyTest {

    @ParameterizedTest
    @ValueSource(ints = {-1000, -1, 0})
    @DisplayName("금액이 양수가 아니면 예외가 발생해야 한다")
    void shouldThrowException_WhenMoneyIsNotPositive(int invalidAmount) {
        // when & then
        assertThatThrownBy(() -> new Money(invalidAmount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 10, 100, 1001})
    @DisplayName("금액이 천원 단위가 아니면 예외가 발생해야 한다")
    void shouldThrowException_WhenMoneyIsNotThousandUnit(int invalidAmount) {
        // when & then
        assertThatThrownBy(() -> new Money(invalidAmount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("금액에 맞는 로또 개수를 정확히 계산해야 한다")
    void shouldCalculateCorrectLottoCount_givenAmount() {
        // given
        Money money = new Money(3000);

        // when
        int lottoCount = money.calculateLottoCount();

        // then
        assertThat(lottoCount).isEqualTo(3);
    }
}
