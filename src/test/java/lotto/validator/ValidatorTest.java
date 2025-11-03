package lotto.validator;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ValidatorTest {
    private Validator validator;

    @BeforeEach
    void setUp() {
        validator = new Validator();
    }

    @DisplayName("구입 금액이 숫자가 아니면 예외가 발생한다.")
    @Test
    void 구입_금액이_숫자가_아니면_예외가_발생한다() {
        String nonNumericInput = "1000a";

        assertThatThrownBy(() -> validator.validatePurchasePrice(nonNumericInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구입 금액이 0 이하면 예외가 발생한다.")
    @Test
    void 구입_금액이_0_이하면_예외가_발생한다() {
        String notBiggerThanZeroInput = "0";

        assertThatThrownBy(() -> validator.validatePurchasePrice(notBiggerThanZeroInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구입 금액이 1000원 단위가 아니면 예외가 발생한다.")
    @Test
    void 구입_금액이_1000원_단위가_아니면_예외가_발생한다() {
        String nonThousandUnitInput = "100";

        assertThatThrownBy(() -> validator.validatePurchasePrice(nonThousandUnitInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호가 숫자가 아니면 예외가 발생한다.")
    @Test
    void 당첨_번호가_숫자가_아니면_예외가_발생한다() {
        String nonNumericInput = "a,b,c,d,e,f";

        assertThatThrownBy(() -> validator.validateWinningNumber(nonNumericInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 숫자가 아니면 예외가 발생한다.")
    @Test
    void 보너스_번호가_숫자가_아니면_예외가_발생한다() {
        String nonNumericInput = "a";

        assertThatThrownBy(() -> validator.validateBonusNumber(nonNumericInput))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
