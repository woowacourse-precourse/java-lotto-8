package lotto.validation;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

class PurchaseValidatorTest {

    @DisplayName("1,000원 단위 입력은 예외가 발생하지 않는다")
    @ParameterizedTest
    @ValueSource(strings = {"1000", "2000", "3000", "999000"})
    void 유효한_금액_검증() {
        assertThatCode(() -> PurchaseValidator.validate("1000"))
                .doesNotThrowAnyException();
    }

    @DisplayName("숫자가 아닌 입력은 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(strings = {"", " ", "woo", "1000원", "1_#@0", "1000.0"})
    void 숫자_아닌_입력_예외(String input) {
        assertThatThrownBy(() -> PurchaseValidator.validate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @DisplayName("1,000원 단위가 아니면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(strings = {"1500", "999", "1001", "12345"})
    void 천원_단위_아님_예외(String input) {
        assertThatThrownBy(() -> PurchaseValidator.validate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @DisplayName("1,000원 미만이거나 음수면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "-1000"})
    void 천원_미만_또는_음수_예외(String input) {
        assertThatThrownBy(() -> PurchaseValidator.validate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }
}