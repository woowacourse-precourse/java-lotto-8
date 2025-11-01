package lotto.input;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

class InputHandlerTest {
    private final InputHandler inputHandler = new InputHandler();

    @DisplayName("금액 입력이 숫자가 아닌 경우 예외가 발생한다.")
    @Test
    void throwExceptionWhenInputIsNotInteger() {
        List<String> invalidInputs = List.of("", "abc", "1,000", " 1000 ");

        invalidInputs.forEach(input -> assertThatIllegalArgumentException()
                .isThrownBy(() -> inputHandler.parseToInteger(input))
                .withMessage("[ERROR] 구입 금액은 숫자여야 합니다."));
    }

    @DisplayName("금액 입력이 null인 경우 예외가 발생한다.")
    @Test
    void throwExceptionWhenInputIsNull() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> inputHandler.parseToInteger(null))
                .withMessage("[ERROR] 구입 금액은 숫자여야 합니다.");
    }

}

