package lotto.util;

import lotto.exception.ExceptionMessage;
import lotto.exception.LottoException;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ParserTest {

    @Test
    void 문자열을_정수로_파싱할_수_있다() {
        String stringNumber = "1";

        int number = Parser.parseInt(stringNumber);

        assertEquals(1, number);
    }

    @Test
    void 문자열_리스트를_정수로_파싱할_수_있다() {
        List<String> stringNumbers = List.of("1", "2", "3", "4", "5", "6");

        List<Integer> number = Parser.parseIntList(stringNumbers);

        assertEquals(List.of(1, 2, 3, 4, 5, 6), number);
    }

    @Test
    void 파싱에_실패하면_예외를_발생한다() {
        String stringNumber = "100j";

        assertThatThrownBy(() -> Parser.parseInt(stringNumber))
                .isInstanceOf(LottoException.class)
                .hasMessage(ExceptionMessage.INTEGER_PARSE_ERROR.message());
    }
}
