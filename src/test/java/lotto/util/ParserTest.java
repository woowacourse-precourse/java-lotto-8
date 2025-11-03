package lotto.util;

import java.util.List;
import java.util.stream.Stream;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

public class ParserTest {

    @DisplayName("String으로 입력된 값을 int로 변환한다.")
    @ParameterizedTest
    @CsvSource(value = {"1000, 1000", "80000, 80000", "7, 7"})
    void parse_StringToInteger(String input, int expected) {
        int actual = Parser.parseStringToInt(input);

        Assertions.assertThat(actual).isEqualTo(expected);
    }

    @DisplayName("String으로 입력된 값을 List<Integer>로 변환한다.")
    @ParameterizedTest
    @MethodSource("provideWinningNumberCase")
    void parse_StringToList(String input, List<Integer> expected) {
        List<Integer> actual = Parser.parseStringToList(input);

        Assertions.assertThat(actual).isEqualTo(expected);
    }

    private static Stream<Arguments> provideWinningNumberCase() {
        return Stream.of(
                Arguments.of("1,2,3,4,5", List.of(1, 2, 3, 4, 5)),
                Arguments.of("7, 8, 9", List.of(7, 8, 9)),
                Arguments.of("45", List.of(45))
        );
    }
}