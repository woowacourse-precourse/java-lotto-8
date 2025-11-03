package lotto.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class InputValidatorTest {

    InputValidator validator = new InputValidator();

    @Test
    @DisplayName("입력 값은 숫자인가?")
    public void parseNumberTest() {
        String inputValue = "1000a";

        assertThatThrownBy(() -> {
            validator.parseNumber(inputValue);
        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 숫자가 아닙니다.");
    }

    @Test
    @DisplayName("입력 값은 음수인가?")
    public void isMinusTest() {
        int inputValue = -1000;

        assertThatThrownBy(() -> {
            validator.isMinus(inputValue);
        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 음수입니다.");
    }

    @Test
    @DisplayName("1,000원 단위인가?")
    public void amountUnitTest() {
        int inputValue = 21500;

        assertThatThrownBy(() -> {
            validator.validateAmountUnit(inputValue);
        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 1,000원 단위로 입력해주세요.");
    }
}
