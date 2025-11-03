package lotto.util;

import static lotto.constant.ErrorMessage.NOT_NUMBER;
import static lotto.constant.ErrorMessage.NOT_POSITIVE_NUMBER;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("숫자 유틸 기능 테스트")
public class NumberUtilsTest {

    @DisplayName("[예외] 숫자가 아닌 문자열이면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(strings = {"일", "이  "})
    void 숫자가_아니면_예외가_발생한다(String input) {
        // act & assert
        assertThatThrownBy(() -> NumberUtils.parsePositiveInt(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(NOT_NUMBER.getMessage());
    }

    @DisplayName("[예외] 음수나 0이면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(strings = {" 0 ", "-2  ", "-10"})
    void 음수나_0이면_예외가_발생한다(String input) {
        // act & assert
        assertThatThrownBy(() -> NumberUtils.parsePositiveInt(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(NOT_POSITIVE_NUMBER.getMessage());
    }

    @DisplayName("[성공] 양의 정수면 예외가 발생하지 않는다")
    @ParameterizedTest
    @ValueSource(strings = {" 2 ", "15  "})
    void 양의_정수면_예외가_발생하지_않는다(String input) {
        // act & assert
        assertDoesNotThrow(() -> NumberUtils.parsePositiveInt(input));
    }
}
