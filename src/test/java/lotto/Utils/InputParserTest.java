package lotto.Utils;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class InputParserTest {
    InputParser inputParser;
    private static final String DELIMITER = ",";

    @BeforeEach
    void setUp() {
        inputParser = new InputParser();
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "1",
        "-1"
    })
    @DisplayName("숫자 하나를 문자열로 입력받아 정수형으로 변환한다.")
    void InputParser_parseInt(String input) {
        Integer parsedInt = inputParser.parseInt(input);

        assertEquals(Integer.parseInt(input), parsedInt);
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "1,2,3,4,5,6",
        "10,20,30,40,50,60",
        "100,200,300,400,500,600",
    })
    @DisplayName("쉼표로 구분된 숫자 문자열을 입력받아 정수형 리스트로 변환한다.")
    void InputParser_parseMultipleInt(String input) {
        List<Integer> parsedIntList = inputParser.parseMultipleInt(input, DELIMITER);

        List<Integer> expectedIntList = Stream.of(input.split(DELIMITER))
            .map(Integer::parseInt)
            .toList();

        assertEquals(expectedIntList, parsedIntList);
    }
}
