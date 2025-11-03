package lotto.presentation;

import lotto.application.message.ErrorMessage;
import lotto.presentation.util.LottoInputValidator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class LottoInputValidatorTest {

    @Nested
    @DisplayName("입력값이 비어있는지 검증")
    class ValidateNotEmpty {

        @Test
        @DisplayName("입력값이 null 또는 공백이면 예외가 발생한다")
        void 입력값이_비어있으면_예외() {
            assertThatThrownBy(() -> LottoInputValidator.validateNotEmpty(" "))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(ErrorMessage.EMPTY_INPUT.getMessage());

            assertThatThrownBy(() -> LottoInputValidator.validateNotEmpty(null))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(ErrorMessage.EMPTY_INPUT.getMessage());
        }

        @Test
        @DisplayName("정상 입력값이면 예외가 발생하지 않는다")
        void 정상_입력값_통과() {
            assertThatCode(() -> LottoInputValidator.validateNotEmpty("123"))
                    .doesNotThrowAnyException();
        }
    }

    @Nested
    @DisplayName("입력값이 숫자인지 검증")
    class ValidateNumeric {

        @Test
        @DisplayName("숫자가 아닌 문자가 포함되면 예외가 발생한다")
        void 숫자_아닌값_예외() {
            assertThatThrownBy(() -> LottoInputValidator.validateNumeric("12a"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(ErrorMessage.NON_NUMERIC_INPUT.getMessage());
        }

        @Test
        @DisplayName("숫자만 포함되어 있으면 통과한다")
        void 숫자만_포함된값_통과() {
            assertThatCode(() -> LottoInputValidator.validateNumeric("12345"))
                    .doesNotThrowAnyException();
        }
    }

    @Nested
    @DisplayName("입력값이 int 범위를 초과하지 않았는지 검증")
    class ValidateIntRange {

        @Test
        @DisplayName("int 범위를 초과하는 값이면 예외가 발생한다")
        void int_범위초과_예외() {
            String overflow = "9999999999999999999999999";
            assertThatThrownBy(() -> LottoInputValidator.validateIntRange(overflow))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(ErrorMessage.OUT_OF_INT_RANGE.getMessage());
        }

        @Test
        @DisplayName("int 범위 내의 숫자는 통과한다")
        void int_범위_정상값_통과() {
            assertThatCode(() -> LottoInputValidator.validateIntRange("12345"))
                    .doesNotThrowAnyException();
        }
    }

    @Nested
    @DisplayName("입력값이 양수인지 검증")
    class ValidatePositive {

        @Test
        @DisplayName("0 이하의 숫자면 예외가 발생한다")
        void 음수또는0_예외() {
            assertThatThrownBy(() -> LottoInputValidator.validatePositive(0))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(ErrorMessage.NON_POSITIVE_NUMBER.getMessage());

            assertThatThrownBy(() -> LottoInputValidator.validatePositive(-5))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(ErrorMessage.NON_POSITIVE_NUMBER.getMessage());
        }

        @Test
        @DisplayName("양수면 통과한다")
        void 양수_정상값_통과() {
            assertThatCode(() -> LottoInputValidator.validatePositive(1000))
                    .doesNotThrowAnyException();
        }
    }
}
