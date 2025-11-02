package lotto.validation;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class PurchaseInputValidatorTest {

    // 예외 케이스
    @Test
    @DisplayName("null이 입력되면 예외가 발생한다")
    void validate_null_throwsException() {
        // when & then
        assertThatThrownBy(() -> PurchaseInputValidator.validate(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("빈 문자열이 입력되면 예외가 발생한다")
    void validate_empty_throwsException() {
        assertThatThrownBy(() -> PurchaseInputValidator.validate(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {" ", "  ", "    ", "    ", "     "})
    @DisplayName("공백만 있는 문자열이 입력되면 예외가 발생한다.")
    void validate_blank_throwsException(String purchaseInput) {
        assertThatThrownBy(() -> PurchaseInputValidator.validate(purchaseInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {" 1000", "1000 ", " 1000 ", "1000  ", "\t1000"})
    @DisplayName("앞뒤에 공백이 있는 숫자도 허용하지 않는다.")
    void validate_inputWithSpace_throwsException(String purchaseInput) {
        assertThatThrownBy(() -> PurchaseInputValidator.validate(purchaseInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"1_000", "1000a", "a1000", "1,000", "1.000"})
    @DisplayName("숫자가 아니면 예외가 발생한다.")
    void validate_notNumber_throwsException(String purchaseInput) {
        assertThatThrownBy(() -> PurchaseInputValidator.validate(purchaseInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1000", "-1", "-5000", "-2147483648"})
    @DisplayName("0 이하의 금액이면 예외가 발생한다.")
    void validate_zeroOrLess_throwsException(String purchaseInput) {
        assertThatThrownBy(() -> PurchaseInputValidator.validate(purchaseInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"1", "100", "500", "750", "999"})
    @DisplayName("1000 미만 금액이면 예외가 발생한다.")
    void validate_lessThanThousand_throwsException(String purchaseInput) {
        assertThatThrownBy(() -> PurchaseInputValidator.validate(purchaseInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"1500", "2750", "1001", "21001", "34500"})
    @DisplayName("1000 단위가 아니면 예외가 발생한다.")
    void validate_notByUnit_throwsException(String purchaseInput) {
        assertThatThrownBy(() -> PurchaseInputValidator.validate(purchaseInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // 정상 케이스
    @ParameterizedTest
    @ValueSource(strings = {"1000", "10000", "214000", "567000", "9999000"})
    @DisplayName("1000 단위의 양의 정수면 통과된다.")
    void validate_byUnit_passes(String purchaseInput) {
        assertThatCode(() -> PurchaseInputValidator.validate(purchaseInput))
                .doesNotThrowAnyException();
    }
}

