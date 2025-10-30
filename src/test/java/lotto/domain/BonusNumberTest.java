package lotto.domain;

import lotto.view.ErrorMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

public class BonusNumberTest
{
    private WinningNumbers testNumbers;

    @BeforeEach
    void setup()
    {
        testNumbers = new WinningNumbers("1,2,3,4,5,6");
    }

    //Int 검증
    @Nested
    @DisplayName("숫자 입력인지, 문자 입력인지 검증")
    class 숫자_입력인지_문자_입력인지_검증
    {
        @ParameterizedTest
        @ValueSource(strings = {"7", "8", "9"})
        @DisplayName("숫자 입력")
        void 숫자_입력(String input)
        {
            assertThatCode(()->new BonusNumber(input, testNumbers))
                    .doesNotThrowAnyException();
        }

        @ParameterizedTest
        @ValueSource(strings = {"칠", "eight", "&"})
        @DisplayName("문자 입력")
        void 문자_입력(String input)
        {
            assertThatThrownBy(()->new PurchaseAmount(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.ERROR.getMessage())
                    .hasMessageContaining(ErrorMessage.NOTINT.getMessage())
                    .hasMessageContaining(ErrorMessage.ASKREPEAT.getMessage());
        }
    }

    //1~45인지 검증
    @Nested
    @DisplayName("범위 밖의 숫자입력 검증")
    class 범위_밖의_숫자입력_검증
    {
        @ParameterizedTest
        @ValueSource(strings = {"7", "8", "9"})
        @DisplayName("정상 입력")
        void 정상_입력(String input)
        {
            assertThatCode(()->new BonusNumber(input, testNumbers))
                    .doesNotThrowAnyException();
        }

        @ParameterizedTest
        @ValueSource(strings = {"0", "46", "-1"})
        @DisplayName("비정상 입력")
        void 비정상_입력(String input)
        {
            assertThatThrownBy(()->new BonusNumber(input, testNumbers))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.ERROR.getMessage())
                    .hasMessageContaining(ErrorMessage.NOTINRANGE.getMessage())
                    .hasMessageContaining(ErrorMessage.ASKREPEAT.getMessage());
        }
    }

    //로또 번호와 중복인지 검증
    @Nested
    @DisplayName("중복 여부 검증")
    class 중복_여부_검증
    {
        @ParameterizedTest
        @ValueSource(strings = {"7", "8", "9"})
        @DisplayName("정상 입력")
        void 정상_입력(String input)
        {
            assertThatCode(()->new BonusNumber(input, testNumbers))
                    .doesNotThrowAnyException();
        }

        @ParameterizedTest
        @ValueSource(strings = {"1", "2", "3", "4", "5", "6"})
        @DisplayName("중복 입력")
        void 비정상_입력(String input)
        {
            assertThatThrownBy(()->new BonusNumber(input, testNumbers))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.ERROR.getMessage())
                    .hasMessageContaining(ErrorMessage.DUPLICATIONBONUS.getMessage())
                    .hasMessageContaining(ErrorMessage.ASKREPEAT.getMessage());
        }
    }

    //보너스 번호 반환
    @Test
    @DisplayName("보너스 번호 반환 여부")
    void 보너스_번호_반환_여부()
    {
        BonusNumber bonusNumber = new BonusNumber("7", testNumbers);

        assertThat(bonusNumber.getNumber()).isEqualTo(7);
    }
}
