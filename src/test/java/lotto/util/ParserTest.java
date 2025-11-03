package lotto.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

import java.util.List;
import org.junit.jupiter.api.Test;

class ParserTest {

    @Test
    void 문자_형식의_숫자를_파싱한다() {
        // given
        String number = "17";
        // when
        int result = Parser.parseToInt(number);
        // then
        assertThat(result).isEqualTo(17);
    }

    @Test
    void 구분자를_기준으로_문자열을_분리한다() {
        // given
        String expression = "10,20,30,40,50,60";
        String delimiter = ",";
        // when
        List<String> parsedExpression = Parser.parseByDelimiter(expression, delimiter);
        // then
        assertAll(
                () -> assertThat(parsedExpression).hasSize(6),
                () -> assertThat(parsedExpression.getFirst()).isEqualTo("10"),
                () -> assertThat(parsedExpression.getLast()).isEqualTo("60")
        );
    }
}
