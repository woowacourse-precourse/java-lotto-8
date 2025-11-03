package lotto.validator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThatCode;

class InputValidatorTest {

    private final InputValidator inputValidator = new InputValidator();

    @DisplayName("구입 금액이 1000원 단위의 숫자인 경우 예외가 발생하지 않는다.")
    @ParameterizedTest
    @ValueSource(strings = {"1000", "8000", "12000"})
    void validatePurchaseAmountSuccess(String input) {
        // when & then
        assertThatCode(() -> inputValidator.validatePurchaseAmount(input))
                .doesNotThrowAnyException();
    }

    @DisplayName("구입 금액이 1000원 단위의 숫자인 경우 해당 int 값을 반환한다.")
    @Test
    void validatePurchaseAmountReturnValue() {
        // when
        int amount = inputValidator.validatePurchaseAmount("8000");
        // then
        assertThat(amount).isEqualTo(8000);
    }

    @DisplayName("구입 금액이 숫자가 아닌 경우 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"abc", " 1000", "1,000", "1000 "})
    void validatePurchaseAmountNotNumericFail(String input) {
        // when & then
        assertThatThrownBy(() -> inputValidator.validatePurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 구입 금액은 숫자여야 합니다.");
    }

    @DisplayName("구입 금액이 1000원 단위가 아닌 경우 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"1001", "1500", "8001"})
    void validatePurchaseAmountUnitFail(String input) {
        // when & then
        assertThatThrownBy(() -> inputValidator.validatePurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
    }

    @DisplayName("구입 금액이 0원 이하인 경우 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"0", "-1000"})
    void validatePurchaseAmountZeroOrNegativeFail(String input) {
        // when & then
        assertThatThrownBy(() -> inputValidator.validatePurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
    }
}