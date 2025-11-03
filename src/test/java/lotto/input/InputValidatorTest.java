package lotto.input;

import static lotto.constant.ErrorMessage.INPUT_BLANK;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("입력값 검증 테스트")
public class InputValidatorTest {

    @DisplayName("[예외] 입력이 null이거나 빈 문자열인 경우 예외가 발생한다.")
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"  ", "\t", "\n"})
    void 입력이_null이거나_빈_문자열인_경우_예외가_발생한다(String input) {
        // act & assert
        assertThatThrownBy(() -> InputValidator.validateNotBlank(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(INPUT_BLANK.getMessage());
    }

    @DisplayName("[성공] 입력이 유효하면 예외가 발생하지 않는다.")
    @ParameterizedTest
    @ValueSource(strings = {"로또", "1, 2, 3, 4, 5"})
    void 입력이_유효하면_예외가_발생하지_않는다(String input) {
        // act & assert
        assertDoesNotThrow(() -> InputValidator.validateNotBlank(input));
    }
}
