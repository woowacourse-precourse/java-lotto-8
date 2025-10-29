package lotto.domain;

import lotto.view.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

public class WinningNumbersTest
{
    //int 검증
    @Nested
    @DisplayName("숫자 입력인지, 문자 입력인지 검증")
    class 숫자_입력인지_문자_입력인지_검증
    {
        @ParameterizedTest
        @ValueSource(strings = {"1,2,3,4,5,6", "1,23,34,45,43,32", "10,9,8,2,4,1"})
        @DisplayName("숫자 입력")
        void 숫자_입력(String input)
        {
            assertThatCode(()->new WinningNumbers(input))
                    .doesNotThrowAnyException();
        }

        @ParameterizedTest
        @ValueSource(strings = {"일,2,3,4,5,6", "1,2.3,34,45,43,32", "10,nine,8,2,4,1", "", "1,,3,4,5,6"})
        @DisplayName("문자 입력")
        void 문자_입력(String input)
        {
            assertThatThrownBy(()->new WinningNumbers(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.ERROR.getMessage())
                    .hasMessageContaining(ErrorMessage.NOTINT.getMessage())
                    .hasMessageContaining(ErrorMessage.ASKREPEAT.getMessage());
        }
    }

    //6개가 입력되었는지 검증
    @Nested
    @DisplayName("6개가 입력되었는지 검증")
    class 여섯개가_입력되었는지_검증
    {
        @ParameterizedTest
        @ValueSource(strings = {"1,2,3,4,5,6", "1,23,34,45,43,32", "10,9,8,2,4,1"})
        @DisplayName("숫자 입력")
        void 정상_입력(String input)
        {
            assertThatCode(()->new WinningNumbers(input))
                    .doesNotThrowAnyException();
        }

        @ParameterizedTest
        @ValueSource(strings = {"2,3,4,5,6", "12,3,4,34,45,43,32", "1"})
        @DisplayName("여섯개가 아닌 입력")
        void 여섯개가_아닌_입력(String input)
        {
            assertThatThrownBy(()->new WinningNumbers(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.ERROR.getMessage())
                    .hasMessageContaining(ErrorMessage.NOTSIX.getMessage())
                    .hasMessageContaining(ErrorMessage.ASKREPEAT.getMessage());
        }
    }

    //1~45의 범위의 입력인지 검증
    @Nested
    @DisplayName("범위 검증")
    class 범위_검증
    {
        @ParameterizedTest
        @ValueSource(strings = {"1,2,3,4,5,6", "1,23,34,45,43,32", "10,9,8,2,4,1"})
        @DisplayName("숫자 입력")
        void 정상_입력(String input)
        {
            assertThatCode(()->new WinningNumbers(input))
                    .doesNotThrowAnyException();
        }

        @ParameterizedTest
        @ValueSource(strings = {"-1,2,3,4,5,6", "0,1,2,3,4,5", "45,56,67,78,89,456"})
        @DisplayName("범위 외 입력")
        void 범위_외_입력(String input)
        {
            assertThatThrownBy(()->new WinningNumbers(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.ERROR.getMessage())
                    .hasMessageContaining(ErrorMessage.NOTINRANGE.getMessage())
                    .hasMessageContaining(ErrorMessage.ASKREPEAT.getMessage());
        }
    }

    //중복 값이 있는 지 검증
    @Nested
    @DisplayName("중복 검증")
    class 중복_검증
    {
        @ParameterizedTest
        @ValueSource(strings = {"1,2,3,4,5,6", "1,23,34,45,43,32", "10,9,8,2,4,1"})
        @DisplayName("숫자 입력")
        void 정상_입력(String input)
        {
            assertThatCode(()->new WinningNumbers(input))
                    .doesNotThrowAnyException();
        }

        @ParameterizedTest
        @ValueSource(strings = {"2,2,3,4,5,6", "12,3,4,34,12,43", "1,1,1,1,1,1"})
        @DisplayName("여섯개가 아닌 입력")
        void 중복_입력(String input)
        {
            assertThatThrownBy(()->new WinningNumbers(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.ERROR.getMessage())
                    .hasMessageContaining(ErrorMessage.DUPLICATION.getMessage())
                    .hasMessageContaining(ErrorMessage.ASKREPEAT.getMessage());
        }
    }

    //로또 번호 반환
    @Test
    @DisplayName("로또 번호 반환")
    void 로또_번호_반환()
    {
        WinningNumbers winningNumbers = new WinningNumbers("1,2,3,4,5,6");
        List<Integer> expected = List.of(1, 2, 3, 4, 5, 6);

        assertThat(winningNumbers.getNumbers()).isEqualTo(expected);
    }
}
