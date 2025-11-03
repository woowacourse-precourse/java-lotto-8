package lotto.util;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class NumberUtilTest {

    @ParameterizedTest
    @ValueSource(strings = {"a", "abc", "1e2", "10.0", "99999999999999999999999"})
    @DisplayName("정수가 아닌 값을 입력하면 예외가 발생해야 한다")
    void shouldThrowException_whenInputIsNotInteger(String input) {
        // when & then
        assertThatThrownBy(() -> NumberUtil.parseInt(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
