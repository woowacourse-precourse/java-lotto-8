package lotto;

import lotto.parser.NumbersParser;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
class NumbersParserTest {
    NumbersParser numbersParser = new NumbersParser();

    @Test
    void 로또_번호의_입력이_포맷을_지키지_않으면_예외가_발생한다() {
        assertThatThrownBy(() -> numbersParser.parse("1;2;3;4;5;6"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_번호의_입력이_포맷을_지키지_않으면_예외가_발생한다2() {
        assertThatThrownBy(() -> numbersParser.parse("1, 2, 3, 4, 5, 6"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_번호는_1부터_45_사이의_자연수가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> numbersParser.parse("1, 2, 3, 4, 5, -1"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_번호는_1부터_45_사이의_자연수가_아니면_예외가_발생한다2() {
        assertThatThrownBy(() -> numbersParser.parse("1, 2, 3, 4, 5, 0.1"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_번호는_1부터_45_사이의_자연수가_아니면_예외가_발생한다3() {
        assertThatThrownBy(() -> numbersParser.parse("1, 2, 3, 4, 5, 100"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
