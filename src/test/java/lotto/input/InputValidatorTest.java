package lotto.input;

import static lotto.constant.ErrorMessage.INPUT_BLANK;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

public class InputValidatorTest {

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"  ", "\t", "\n"})
    void 입력이_null이거나_빈_문자열인_경우_예외가_발생한다(String input) {
        // act & assert
        assertThatThrownBy(() -> InputValidator.validateNotBlank(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(INPUT_BLANK.getMessage());
    }
    
    @ParameterizedTest
    @ValueSource(strings = {"로또", "1, 2, 3, 4, 5"})
    void 입력이_유효하면_예외가_발생하지_않는다(String input) {
        // act & assert
        assertThatCode(() -> InputValidator.validateNotBlank(input))
                .doesNotThrowAnyException();
    }
}
