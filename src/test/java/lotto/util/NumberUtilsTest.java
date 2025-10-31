package lotto.util;

import static lotto.constant.ErrorMessage.NOT_NUMBER;
import static lotto.constant.ErrorMessage.NOT_POSITIVE_NUMBER;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class NumberUtilsTest {

    @ParameterizedTest
    @ValueSource(strings = {"일", "이  "})
    void 숫자가_아니면_예외가_발생한다(String input) {
        // act & assert
        assertThatThrownBy(() -> NumberUtils.parsePositiveInt(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(NOT_NUMBER.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {" 0 ", "-2  ", "-10"})
    void 음수나_0이면_예외가_발생한다(String input) {
        // act & assert
        assertThatThrownBy(() -> NumberUtils.parsePositiveInt(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(NOT_POSITIVE_NUMBER.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {" 2 ", "15  "})
    void 양의_정수면_예외가_발생하지_않는다(String input) {
        // act & assert
        assertDoesNotThrow(() -> NumberUtils.parsePositiveInt(input));
    }
}
