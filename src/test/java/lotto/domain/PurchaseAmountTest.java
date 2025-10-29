package lotto.domain;

import lotto.view.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.NoSuchElementException;

import static org.assertj.core.api.Assertions.*;

public class PurchaseAmountTest
{
    //Int 검증
    @Nested
    @DisplayName("숫자 입력인지, 문자 입력인지 검증")
    class 숫자_입력인지_문자_입력인지_검증
    {
        @ParameterizedTest
        @ValueSource(strings = {"1000", "2000", "3000"})
        @DisplayName("숫자 입력")
        void 숫자_입력(String input)
        {
            assertThatCode(()->new PurchaseAmount(input))
                    .doesNotThrowAnyException();
        }

        @ParameterizedTest
        @ValueSource(strings = {"thousand", "이천", "3,000"})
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

    //음수 검증
    @Nested
    @DisplayName("입력이 양수인지 검증")
    class 입력이_양수인지_검증
    {
        @ParameterizedTest
        @ValueSource(strings = {"1000", "2000", "3000"})
        @DisplayName("양수 입력")
        void 양수_입력(String input)
        {
            assertThatCode(()->new PurchaseAmount(input))
                    .doesNotThrowAnyException();
        }

        @ParameterizedTest
        @ValueSource(strings = {"-1000", "0", "-3000"})
        @DisplayName("문자 입력")
        void 음수_입력(String input)
        {
            assertThatThrownBy(()->new PurchaseAmount(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.ERROR.getMessage())
                    .hasMessageContaining(ErrorMessage.NEGATIVE.getMessage())
                    .hasMessageContaining(ErrorMessage.ASKREPEAT.getMessage());
        }
    }

    //천원 단위인지 검증
    @Nested
    @DisplayName("천원단위 인지 검증")
    class 천원단위_인지_검증
    {
        @Test
        @DisplayName("정상 입력")
        void 정상_입력()
        {
            PurchaseAmount purchaseAmount = new PurchaseAmount("8000");
            assertThat(purchaseAmount.getValue()).isEqualTo(8000);
        }

        @ParameterizedTest
        @ValueSource(strings = {"500", "1230", "123"})
        @DisplayName("비정상 입력")
        void 비정상_입력(String input)
        {
            assertThatThrownBy(()->new PurchaseAmount(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.ERROR.getMessage())
                    .hasMessageContaining(ErrorMessage.THOUSAND.getMessage())
                    .hasMessageContaining(ErrorMessage.ASKREPEAT.getMessage());
        }
    }

    //로또 갯수 반환
    @Test
    @DisplayName("갯수 반환할 수 있는지 검증")
    void 갯수_반환할_수_있는지_검증()
    {
        PurchaseAmount purchaseAmount = new PurchaseAmount("8000");

        assertThat(purchaseAmount.getLottoCount()).isEqualTo(8);
    }

    //입력 값 반환
    @Test
    @DisplayName("입력을 반환할 수 있는지 검증")
    void 입력을_반환할_수_있는지_검증()
    {
        PurchaseAmount purchaseAmount = new PurchaseAmount("8000");

        assertThat(purchaseAmount.getValue()).isEqualTo(8000);
    }
}
