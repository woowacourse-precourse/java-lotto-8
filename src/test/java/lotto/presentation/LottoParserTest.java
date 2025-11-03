package lotto.presentation;

import lotto.application.message.ErrorMessage;
import lotto.presentation.util.LottoParser;
import lotto.presentation.util.LottoInputValidator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoParserTest {

    @Nested
    @DisplayName("stringToInt 메서드 테스트")
    class StringToIntTest {

        @Test
        @DisplayName("정상적인 숫자 문자열을 int로 변환한다")
        void 정상_숫자_입력() {
            int result = LottoParser.stringToInt("12345");
            assertThat(result).isEqualTo(12345);
        }

        @Test
        @DisplayName("입력이 비어 있으면 예외 발생")
        void 비어있는_입력_예외() {
            assertThatThrownBy(() -> LottoParser.stringToInt(" "))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.EMPTY_INPUT.getMessage());
        }

        @Test
        @DisplayName("숫자가 아닌 입력은 예외 발생")
        void 숫자_아닌_입력_예외() {
            assertThatThrownBy(() -> LottoParser.stringToInt("10a0"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.NON_NUMERIC_INPUT.getMessage());
        }

        @Test
        @DisplayName("음수 입력 시 예외 발생")
        void 음수_입력_예외() {
            assertThatThrownBy(() -> LottoParser.stringToInt("-1000"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.NON_POSITIVE_NUMBER.getMessage());
        }

        @Test
        @DisplayName("0 입력 시 예외 발생")
        void 영_입력_예외() {
            assertThatThrownBy(() -> LottoParser.stringToInt("0"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.NON_POSITIVE_NUMBER.getMessage());
        }

        @Test
        @DisplayName("int 범위를 넘으면 예외 발생")
        void int_범위_초과_예외() {
            String overInt = String.valueOf((long) Integer.MAX_VALUE + 10);
            assertThatThrownBy(() -> LottoParser.stringToInt(overInt))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.OUT_OF_INT_RANGE.getMessage());
        }
    }

    @Nested
    @DisplayName("stringToIntegerList 메서드 테스트")
    class StringToIntegerListTest {

        @Test
        @DisplayName("쉼표로 구분된 숫자 문자열을 리스트로 변환한다")
        void 정상_리스트_변환() {
            List<Integer> result = LottoParser.stringToIntegerList("1, 2, 3, 4, 5, 6");
            assertThat(result).containsExactly(1, 2, 3, 4, 5, 6);
        }

        @Test
        @DisplayName("리스트 내 숫자가 아닌 값이 있으면 예외 발생")
        void 숫자_아닌값_리스트_예외() {
            assertThatThrownBy(() -> LottoParser.stringToIntegerList("1,2,a,4,5,6"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.NON_NUMERIC_INPUT.getMessage());
        }

        @Test
        @DisplayName("비어있는 입력은 예외 발생")
        void 리스트_비어있는_입력_예외() {
            assertThatThrownBy(() -> LottoParser.stringToIntegerList(" "))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ErrorMessage.EMPTY_INPUT.getMessage());
        }
    }

    @Nested
    @DisplayName("formatPrize 메서드 테스트")
    class FormatPrizeTest {

        @Test
        @DisplayName("천 단위 콤마로 금액을 포맷팅한다")
        void 금액_포맷팅_테스트() {
            String formatted = LottoParser.formatPrize(1234567);
            assertThat(formatted).isEqualTo("1,234,567");
        }
    }
}

