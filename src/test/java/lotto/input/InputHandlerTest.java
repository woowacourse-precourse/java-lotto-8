package lotto.input;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

class InputHandlerTest {
    private final InputHandler inputHandler = new InputHandler();

    @DisplayName("1, 2, 3, 4, 5, 6의 형식이 아닌 경우 예외가 발생한다")
    @Test
    void throwExceptionWhenFormatIsInvalid() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> inputHandler.parseToIntegerList("1, 2, 3, 4, 5, 6"))
                .withMessage("[ERROR] 당첨 번호는 숫자여야 합니다.");
    }

    @DisplayName("당첨 번호 입력이 숫자 형식이 아닌 경우 예외가 발생한다")
    @Test
    void throwExceptionWhenWinningNumbersIsNotNumber() {
        List<String> invalidInputs = List.of("", "abc", "a,b,c,d,e,f", "1,2,3,4,5,abc");

        invalidInputs.forEach(input -> assertThatIllegalArgumentException()
                .isThrownBy(() -> inputHandler.parseToIntegerList(input))
                .withMessage("[ERROR] 당첨 번호는 숫자여야 합니다."));
    }

    @DisplayName("보너스 번호 입력이 단일 숫자가 아닌 경우 예외가 발생한다")
    @Test
    void throwExceptionWhenBonusNumberIsNotSingleNumber() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> inputHandler.validateIsSingleNumber("1,2"))
                .withMessage("[ERROR] 보너스 번호는 단일 숫자여야 합니다.");

        assertThatIllegalArgumentException()
                .isThrownBy(() -> inputHandler.validateIsSingleNumber("1,2,3"))
                .withMessage("[ERROR] 보너스 번호는 단일 숫자여야 합니다.");
    }
}

