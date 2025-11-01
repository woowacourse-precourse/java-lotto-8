package lotto.util;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class ParserTest {

    @DisplayName("String으로 입력된 값을 int로 변환한다.")
    @ParameterizedTest
    @CsvSource(value = {"1000, 1000", "80000, 80000", "7, 7"})
    void parse_StringToInteger(String input, int expected) {
        int actual = Parser.parseStringToInt(input);

        Assertions.assertThat(actual).isEqualTo(expected);
    }
}