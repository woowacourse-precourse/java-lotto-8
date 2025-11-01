package lotto.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class ValidatorTest {

    @Test
    @DisplayName("정상적인 숫자 입력값은 그대로 반환된다")
    void validNumberInput() {
        int result = Validator.validatePurchaseAmount("8000");
        assertThat(result).isEqualTo(8000);
    }

    @Test
    @DisplayName("소수 입력 시 예외가 발생한다")
    void decimalInputThrowsException() {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount("3.14"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessage.NOT_A_NUMBER);
    }

    @Test
    @DisplayName("음수 입력 시 예외가 발생한다")
    void negativeNumberThrowsException() {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount("-500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessage.NEGATIVE_NUMBER);
    }

    @Test
    @DisplayName("숫자가 아닌 문자가 포함된 입력 시 예외가 발생한다")
    void nonNumericInputThrowsException() {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount("1000j"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessage.NOT_A_NUMBER);
    }

    @Test
    @DisplayName("완전히 숫자가 아닌 입력 시 예외가 발생한다")
    void pureAlphabetInputThrowsException() {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessage.NOT_A_NUMBER);
    }

    @Test
    @DisplayName("공백 문자열 입력 시 예외가 발생한다")
    void blankInputThrowsException() {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount(" "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessage.NOT_A_NUMBER);
    }

    @Test
    @DisplayName("콤마가 포함된 숫자 입력(1,000)은 예외를 발생시킨다")
    void numberWithCommaThrowsException() {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount("1,000"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessage.NOT_A_NUMBER);
    }

    @Test
    @DisplayName("공백이 포함된 숫자 입력(1 000)은 예외를 발생시킨다")
    void numberWithSpaceThrowsException() {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount("1 000"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessage.NOT_A_NUMBER);
    }

}
