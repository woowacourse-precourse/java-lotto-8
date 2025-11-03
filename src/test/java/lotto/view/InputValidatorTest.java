package lotto.view;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class InputValidatorTest {

    @Test
    void 정상적인_금액이면_정수로_반환된다() {
        int result = InputValidator.validatePurchaseAmount("8000");
        assertThat(result).isEqualTo(8000);
    }

    @Test
    void 숫자가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> InputValidator.validatePurchaseAmount("8천원"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자");
    }

    @Test
    void 음수면_예외가_발생한다() {
        assertThatThrownBy(() -> InputValidator.validatePurchaseAmount("-1000"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("0보다 커야");
    }

    @Test
    void 천원단위가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> InputValidator.validatePurchaseAmount("850"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1,000원 단위");
    }
}
