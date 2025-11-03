package lotto.validator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class PurchaseAmountValidatorTest {
    @Test
    void 정상적인_구입_금액_검증() {
        int result = PurchaseAmountValidator.validate("8000");

        assertThat(result).isEqualTo(8000);
    }

    @Test
    void 천원_단위가_아닌_경우_예외() {
        assertThatThrownBy(() -> PurchaseAmountValidator.validate("1500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 천원_미만인_경우_예외() {
        assertThatThrownBy(() -> PurchaseAmountValidator.validate("500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 음수인_경우_예외() {
        assertThatThrownBy(() -> PurchaseAmountValidator.validate("-1000"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 숫자가_아닌_경우_예외() {
        assertThatThrownBy(() -> PurchaseAmountValidator.validate("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 빈_문자열_입력시_예외() {
        assertThatThrownBy(() -> PurchaseAmountValidator.validate(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}
