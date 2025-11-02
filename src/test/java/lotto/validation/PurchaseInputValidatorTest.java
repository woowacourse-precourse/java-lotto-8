package lotto.validation;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class PurchaseInputValidatorTest {

    private final PurchaseInputValidator inputValidator = new PurchaseInputValidator();

    // 예외 케이스
    @Test
    @DisplayName("구매금액 입력에 null이 들어오면 예외가 발생한다.")
    void purchaseInput_null_throwsException() {
        // when & then
        assertThatThrownBy(() -> inputValidator.validate(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("구매금액 입력에 빈 문자열이 들어오면 예외가 발생한다.")
    void purchaseInput_empty_throwsException() {
        assertThatThrownBy(() -> inputValidator.validate(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {" ", "  ", "   ", "\t", "\n"})
    @DisplayName("구매금액 입력에 공백만 있는 문자열이 들어오면 예외가 발생한다.")
    void purchaseInput_blank_throwsException(String purchaseInput) {
        assertThatThrownBy(() -> inputValidator.validate(purchaseInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {" 1000", "1000 ", " 1000 ", "1000  ", "\t1000"})
    @DisplayName("구매금액 입력에 앞뒤에 공백이 포함된 숫자가 들어오면 예외가 발생한다.")
    void purchaseInput_containsSpace_throwsException(String purchaseInput) {
        assertThatThrownBy(() -> inputValidator.validate(purchaseInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"1_000", "1000a", "a1000", "1,000", "1.000"})
    @DisplayName("구매금액 입력에 숫자가 아닌 값이 들어오면 예외가 발생한다.")
    void purchaseInput_notNumber_throwsException(String purchaseInput) {
        assertThatThrownBy(() -> inputValidator.validate(purchaseInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1000", "-1", "-5000", "-2147483648"})
    @DisplayName("구매금액 입력에 0 이하의 값이 들어오면 예외가 발생한다.")
    void purchaseInput_lessThanZero_throwsException(String purchaseInput) {
        assertThatThrownBy(() -> inputValidator.validate(purchaseInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"1", "100", "500", "750", "999"})
    @DisplayName("구매금액 입력에 1000 미만의 값이 들어오면 예외가 발생한다.")
    void purchaseInput_lessThanThousand_throwsException(String purchaseInput) {
        assertThatThrownBy(() -> inputValidator.validate(purchaseInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"1500", "2750", "1001", "21001", "34500"})
    @DisplayName("구매금액 입력에 1000 단위가 아닌 값이 들어오면 예외가 발생한다.")
    void purchaseInput_notByUnit_throwsException(String purchaseInput) {
        assertThatThrownBy(() -> inputValidator.validate(purchaseInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // 정상 케이스
    @ParameterizedTest
    @ValueSource(strings = {"1000", "10000", "214000", "567000", "9999000"})
    @DisplayName("구매금액 입력이 1000 단위의 양의 정수이면 통과된다.")
    void purchaseInput_byUnit_passes(String purchaseInput) {
        assertThatCode(() -> inputValidator.validate(purchaseInput))
                .doesNotThrowAnyException();
    }
}

