package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class InputValidatorTest {
    private static final String ERROR_MESSAGE = "[ERROR]";

    /**
     * isNullOrEmpty
     */
    @DisplayName("isNullOrEmpty() — null 또는 빈 문자열일 때 예외 발생")
    @ParameterizedTest
    @CsvSource(value = {",", "''"})
    void isNullOrEmpty_예외발생(String input) {
        assertThatThrownBy(() -> InputValidator.isNullOrEmpty(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ERROR_MESSAGE);
    }

    @Test
    void isNullOrEmpty_정상_입력_시_예외없음() {
        InputValidator.isNullOrEmpty("abc");
    }

    /**
     *  parseToInt
     */
    @Test
    void parseToInt_숫자문자열_정상입력() {
        int result = InputValidator.parseToInt("123");
        assertThat(result).isEqualTo(123);
    }

    @Test
    void parseToInt_문자입력_예외발생() {
        assertThatThrownBy(() -> InputValidator.parseToInt("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ERROR_MESSAGE);
    }

    /**
     * dividedByThousand
     */
    @DisplayName("dividedByThousand() — 1000으로 나누어 떨어지면 나눈 값 반환")
    @ParameterizedTest
    @CsvSource({"1000,1", "8000,8", "12000,12"})
    void dividedByThousand_정상(int input, int expected) {
        int result = InputValidator.dividedByThousand(input);
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void dividedByThousand_1000으로_나누어_떨어지지_않을_때_예외발생() {
        assertThatThrownBy(() -> InputValidator.dividedByThousand(7100))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ERROR_MESSAGE);
    }

    /**
     * parseWithComma
     */
    @Test
    void parseWithComma_정상입력() {
        List<String> result = InputValidator.parseWithComma("1,2,3");
        assertThat(result).containsExactly("1", "2", "3");
    }

    @Test
    void parseWithComma_문자_사이_빈칸_정상작동() {
        List<String> result = InputValidator.parseWithComma("1, 2, 3");
        assertThat(result).containsExactly("1", "2", "3");
    }

    /**
     * isOutOfRange
     */
    @Test
    void isOutOfRange_범위이내_예외없음() {
        InputValidator.isOutOfRange(1);
    }

    @DisplayName("isOutOfRange() — 0이하 45초과 시 에외 발생")
    @ParameterizedTest
    @ValueSource(ints = {0, 46})
    void isOutOfRange_예외발생(int input) {
        assertThatThrownBy(() -> InputValidator.isOutOfRange(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ERROR_MESSAGE);
    }



}