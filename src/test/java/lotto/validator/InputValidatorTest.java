package lotto.validator;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

class InputValidatorTest {

    @ParameterizedTest
    @NullSource
    @EmptySource
    @ValueSource(strings = {" ", "\n", "\t"})
    @DisplayName("입력값이 비어있거나 공백 문자로만 구성된 경우 예외가 발생해야 한다")
    void shouldThrowException_whenInputIsBlankOrEmpty(String input) {
        // when & then
        assertThatThrownBy(() -> InputValidator.validateNotEmpty(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
