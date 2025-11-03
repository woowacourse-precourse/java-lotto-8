package lotto.validation;

import lotto.error.ErrorMessages;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LottoInputParserTest {

    @Test
    @DisplayName("쉼표로 구분된 숫자 문자열을 올바르게 파싱한다")
    void parseNumberList_success() {
        List<Integer> result = LottoInputParser.parseNumberList("1, 2, 3, 4, 5, 6");
        assertEquals(List.of(1, 2, 3, 4, 5, 6), result);
    }

    @Test
    @DisplayName("불필요한 공백이 포함되어도 정상 파싱된다")
    void parseNumberList_withSpaces() {
        List<Integer> result = LottoInputParser.parseNumberList(" 10 , 20 ,30 , 40 ");
        assertEquals(List.of(10, 20, 30, 40), result);
    }

    @Test
    @DisplayName("숫자가 아닌 값이 포함되면 예외가 발생한다")
    void parseNumberList_invalidInput() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> LottoInputParser.parseNumberList("1, a, 3")
        );
        assertTrue(ex.getMessage().contains(ErrorMessages.INVALID_NUMBER_INPUT));
    }

    @Test
    @DisplayName("빈 문자열 입력 시 예외가 발생한다")
    void parseNumberList_emptyInput() {
        assertThrows(IllegalArgumentException.class, () -> LottoInputParser.parseNumberList(""));
    }

    @Test
    @DisplayName("단일 숫자 문자열을 올바르게 파싱한다")
    void parseSingleNumber_success() {
        int result = LottoInputParser.parseSingleNumber(" 42 ");
        assertEquals(42, result);
    }

    @Test
    @DisplayName("단일 숫자 입력이 숫자가 아니면 예외 발생")
    void parseSingleNumber_invalidInput() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> LottoInputParser.parseSingleNumber("abc")
        );
        assertTrue(ex.getMessage().contains(ErrorMessages.INVALID_NUMBER_INPUT));
    }

    @Test
    @DisplayName("단일 숫자 입력이 비어있으면 예외 발생")
    void parseSingleNumber_emptyInput() {
        assertThrows(IllegalArgumentException.class, () -> LottoInputParser.parseSingleNumber(""));
    }
}
