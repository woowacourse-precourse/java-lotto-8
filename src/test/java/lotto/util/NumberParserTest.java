package lotto.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;

import lotto.common.util.NumberParser;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class NumberParserTest {

    @Nested
    class 기능_테스트 {

        @Test
        void 구분자로_구분된_정수들을_파싱한다() {
            assertThat(NumberParser.parseNumbers("1,2,3,4,5,6"))
                    .containsExactly(1, 2, 3, 4, 5, 6);
        }

        @Test
        void 공백이_있어도_정상적으로_파싱한다() {
            assertAll(
                    () -> assertThat(NumberParser.parseNumbers("1, 2, 3, 4, 5, 6"))
                            .containsExactly(1, 2, 3, 4, 5, 6),
                    () -> assertThat(NumberParser.parseNumbers(" 1 , 2 ,3 , 4,5 ,6 "))
                            .containsExactly(1, 2, 3, 4, 5, 6)
            );
        }
    }

    @Nested
    class 예외_테스트 {

        @Test
        void 숫자가_아닌_문자가_있으면_예외가_발생한다() {
            assertThatThrownBy(() -> NumberParser.parseNumbers("1,2,a,4,5,6"))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void 구분자_사이_숫자가_없으면_예외가_발생한다() {
            assertThatThrownBy(() -> NumberParser.parseNumbers("1,,3,4,5,6"))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void 입력의_앞_뒤에_구분자가_존재하면_예외가_발생한다() {
            assertAll(
                    () -> assertThatThrownBy(() -> NumberParser.parseNumbers(",1,2,3,4,5,6"))
                            .isInstanceOf(IllegalArgumentException.class),
                    () -> assertThatThrownBy(() -> NumberParser.parseNumbers("1,2,3,4,5,6,"))
                            .isInstanceOf(IllegalArgumentException.class)
            );
        }

        @Test
        void 정수_범위를_초과하면_예외가_발생한다() {
            assertThatThrownBy(() -> NumberParser.parseInt("2147483648"))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void 정수_범위를_초과하는_값이_하나라도_있으면_예외가_발생한다() {
            assertThatThrownBy(() -> NumberParser.parseNumbers("1,2,2147483648,4,5,6"))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }
}
