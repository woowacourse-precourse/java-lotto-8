package lotto.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class InputParserTest {

    @Nested
    @DisplayName("당첨 번호 입력 파싱")
    class ParseWinningNumbers {

        @Test
        @DisplayName("쉼표로 구분된 6개의 숫자 입력이면 정상적으로 파싱된다")
        void validCommaSeparatedNumbers() {
            // given
            String input = "1,2,3,4,5,6";

            // when
            List<Integer> result = InputParser.parseWinningNumbers(input);

            // then
            assertThat(result).containsExactly(1, 2, 3, 4, 5, 6);
        }

        @Test
        @DisplayName("공백이 포함되어도 정상적으로 파싱된다")
        void validNumbersWithSpaces() {
            // given
            String input = " 1 , 2 , 3 , 4 , 5 , 6 ";

            // when
            List<Integer> result = InputParser.parseWinningNumbers(input);

            // then
            assertThat(result).containsExactly(1, 2, 3, 4, 5, 6);
        }

        @Test
        @DisplayName("숫자가 아닌 값이 포함되면 예외 발생")
        void nonNumericInputThrowsException() {
            // given
            String input = "1,2,three,4,5,6";

            // when & then
            assertThatThrownBy(() -> InputParser.parseWinningNumbers(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        }

    }
}
