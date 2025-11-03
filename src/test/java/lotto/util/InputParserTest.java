package lotto.util;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputParserTest {

    @Test
    @DisplayName("문자열을 정수로 변환한다")
    void parseAmount() {
        assertThat(InputParser.parseAmount("1000")).isEqualTo(1000);
        assertThat(InputParser.parseAmount("8000")).isEqualTo(8000);
    }

    @Test
    @DisplayName("공백이 포함된 문자열을 정수로 변환한다")
    void parseAmountWithSpaces() {
        assertThat(InputParser.parseAmount(" 1000 ")).isEqualTo(1000);
    }

    @Test
    @DisplayName("숫자가 아닌 문자열은 예외가 발생한다")
    void parseAmountInvalid() {
        assertThatThrownBy(() -> InputParser.parseAmount("abc"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("빈 문자열은 예외가 발생한다")
    void parseAmountEmpty() {
        assertThatThrownBy(() -> InputParser.parseAmount(""))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> InputParser.parseAmount("   "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("null은 예외가 발생한다")
    void parseAmountNull() {
        assertThatThrownBy(() -> InputParser.parseAmount(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("쉼표로 구분된 숫자를 리스트로 변환한다")
    void parseNumbers() {
        List<Integer> numbers = InputParser.parseNumbers("1,2,3,4,5,6");
        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    @DisplayName("공백이 포함된 숫자 문자열을 리스트로 변환한다")
    void parseNumbersWithSpaces() {
        List<Integer> numbers = InputParser.parseNumbers(" 1 , 2 , 3 , 4 , 5 , 6 ");
        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    @DisplayName("숫자가 아닌 값이 포함되면 예외가 발생한다")
    void parseNumbersInvalid() {
        assertThatThrownBy(() -> InputParser.parseNumbers("1,2,a,4,5,6"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("빈 문자열은 예외가 발생한다")
    void parseNumbersEmpty() {
        assertThatThrownBy(() -> InputParser.parseNumbers(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("로또 번호입력값이 쉼표로 끝나면 예외가 발생한다")
    void parseNumbersTrailingComma() {
        assertThatThrownBy(() -> InputParser.parseNumbers("1,2,3,4,5,6,"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
