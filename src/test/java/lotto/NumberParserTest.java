package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.exception.NotNumberException;
import lotto.model.parser.NumberParser;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class NumberParserTest {

    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5,6", "1, 2, 3, 4, 5, 6"})
    void 정상적인_입력에_대한_테스트(String input) {
        assertThat(NumberParser.parseNumbers(input))
                .hasSize(6)
                .containsExactly(1, 2, 3, 4, 5, 6);
    }

    @ParameterizedTest
    @ValueSource(strings = {"A,B,1,2,3,4", "1A,2B,3C,4D,5E,6F"})
    void 숫자가_아닌_입력은_에러를_반환한다(String input) {
        assertThatThrownBy(() -> NumberParser.parseNumbers(input))
                .isInstanceOf(NotNumberException.class);
    }
}
