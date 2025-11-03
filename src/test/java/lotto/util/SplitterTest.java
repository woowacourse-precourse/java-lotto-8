package lotto.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SplitterTest {
    private static Stream<Arguments> provideNumbers() {
        return Stream.of(
                Arguments.of("1,2,3,4,5,6", List.of("1", "2", "3", "4", "5", "6")),
                Arguments.of("1, 2, 3, 4, 5, 6", List.of("1", "2", "3", "4", "5", "6")),
                Arguments.of("1,,2,3,4,5", List.of("1", "2", "3", "4", "5"))
        );
    }

    @ParameterizedTest
    @MethodSource("provideNumbers")
    @DisplayName("문자열을 ,를 구분자로 사용하여 분리한다")
    void success_splitStringByCommaTest(String value, List<String> expected) {
        // when
        List<String> split = Splitter.split(value);
        // then
        assertEquals(expected, split);
    }
}