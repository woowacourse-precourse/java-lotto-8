package lotto.view.input.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputValidatorTest {
    private final InputValidator validator = new InputValidator();

    @DisplayName("구매 금액이 숫자가 아니면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"1000j", "abcd", "1000.5"})
    void 금액_숫자_형식_예외(String invalidInput) {
        assertThatThrownBy(() -> validator.validatePurchase(invalidInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 금액은 숫자여야 합니다.");
    }

    @DisplayName("구매 금액이 1000원 단위가 아니면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"1500", "999", "2500"})
    void 금액_1000원_단위_예외(String invalidInput) {
        assertThatThrownBy(() -> validator.validatePurchase(invalidInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 금액은 1000원 단위의 양수여야 합니다.");
    }

    @DisplayName("구매 금액이 양수가 아니면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"0", "-1000"})
    void 금액_양수_예외(String invalidInput) {
        assertThatThrownBy(() -> validator.validatePurchase(invalidInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 금액은 1000원 단위의 양수여야 합니다.");
    }


    @DisplayName("로또 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5,46", "0,1,2,3,4,5", "100"})
    void 로또_번호_범위_예외(String invalidInput) {
        assertThatThrownBy(() -> validator.validateLottoNumber(invalidInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("당첨 번호 입력에 숫자가 아닌 문자가 포함되면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"1,2,a,4,5,6", "1.5,2,3,4,5,6"})
    void 로또_번호_형식_예외(String invalidInput) {
        assertThatThrownBy(() -> validator.validateLottoNumber(invalidInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 숫자여야 합니다.");
    }
}