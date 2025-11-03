package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoNumberTest {

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -2, -10, -100})
    @DisplayName("1보다 작으면 예외가 발생해야 한다")
    void shouldThrowException_whenNumberIsLessThanOne(int value) {
        // when & then
        assertThatThrownBy(() -> new LottoNumber(value))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(ints = {46, 47, 48, 100, 1000})
    @DisplayName("45보다 크면 예외가 발생해야 한다")
    void shouldThrowException_whenNumberIsGreaterThanFortyFive(int value) {
        // when & then
        assertThatThrownBy(() -> new LottoNumber(value))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
