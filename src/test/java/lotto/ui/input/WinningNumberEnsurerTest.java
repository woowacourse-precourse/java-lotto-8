package lotto.ui.input;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;
import lotto.exception.ErrorMessage;
import lotto.util.Converter;
import lotto.util.Validator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class WinningNumberEnsurerTest {

    private final Converter converter = new Converter();
    private final Validator validator = new Validator();
    private final WinningNumberEnsurer winningNumberEnsurer = new WinningNumberEnsurer(converter, validator);

    @Test
    @DisplayName("정상적인 입력인 경우 List<Integer> 로 입력을 잘 반환한다.")
    void WinningNumberEnsurer_executeWithRetry_success() {
        //given
        String userInput = "1, 2, 3, 4, 5, 6";
        Supplier<String> inputSupplier = () -> userInput;

        List<Integer> outputs = winningNumberEnsurer.executeWithRetry(inputSupplier);

        assertEquals(outputs, List.of(1, 2, 3, 4, 5, 6));
    }

    @ParameterizedTest
    @MethodSource("badWinningNumbersInputs")
    void WinningNumberEnsurer_doExecute_fail(String input, String expectedMessage) {
        ErrorMessage errorMessage = ErrorMessage.valueOf(expectedMessage);

        assertThatThrownBy(
                () -> winningNumberEnsurer.doExecute(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(errorMessage.toString());
    }

    static Stream<Arguments> badWinningNumbersInputs() {
        return Stream.of(
                //공백 오류
                Arguments.of(
                        "", "EMPTY_ERROR"
                ),
                Arguments.of(
                        " ", "EMPTY_ERROR"
                ),
                // 숫자 형식 오류
                Arguments.of(
                        "1, a, 3, 4, 5, 6", "INPUT_ERROR"
                ),
                Arguments.of(
                        "1, 2, 3, 4, 5, 6.5", "INPUT_ERROR"
                ),
                //개수 오류
                Arguments.of(
                        "1, 2, 3, 4, 5", "LOTTO_SIZE_ERROR"
                ),
                Arguments.of(
                        "1, 2", "LOTTO_SIZE_ERROR"
                ),
                Arguments.of(
                        "1, 2, 3, 4, 5, 6, 7", "LOTTO_SIZE_ERROR"
                ),
                //범위 오류 테스트
                Arguments.of(
                        "45, 46, 47, 48, 49, 50", "LOTTO_NUMBER_RANGE_ERROR"
                ),
                Arguments.of(
                        "41, 42, 43, 44, 45, 46", "LOTTO_NUMBER_RANGE_ERROR"
                ),
                //중복 오류
                Arguments.of(
                        "1, 2, 3, 4, 5, 1", "NUMBER_UNIQUENESS_ERROR"
                ),
                Arguments.of(
                        "1, 1, 1, 1, 1, 1", "NUMBER_UNIQUENESS_ERROR"
                )
        );
    }


}