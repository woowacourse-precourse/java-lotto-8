package lotto.validator;

import static lotto.common.TestConstants.ERROR_MESSAGE_PREFIX;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.domain.validator.PurchaseAmountValidator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PurchaseAmountValidatorTest {

    @DisplayName("구입_금액이_1000원_단위면_검증에_성공한다")
    @Test
    void 구입_금액이_1000원_단위면_검증에_성공한다() {
        // given
        int purchaseAmount = 5000;

        // when & then
        assertThatCode(() -> PurchaseAmountValidator.validate(purchaseAmount))
                .doesNotThrowAnyException();
    }

    @DisplayName("구입_금액이_1000원_단위가_아니면_예외가_발생한다")
    @Test
    void 구입_금액이_1000원_단위가_아니면_예외가_발생한다() {
        // given
        int purchaseAmount = 5500;

        // when & then
        assertThatThrownBy(() -> PurchaseAmountValidator.validate(purchaseAmount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ERROR_MESSAGE_PREFIX);
    }

    @DisplayName("구입_금액이_0원이면_예외가_발생한다")
    @Test
    void 구입_금액이_0원이면_예외가_발생한다() {
        // given
        int purchaseAmount = 0;

        // when & then
        assertThatThrownBy(() -> PurchaseAmountValidator.validate(purchaseAmount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ERROR_MESSAGE_PREFIX);
    }

    @DisplayName("구입_금액이_음수면_예외가_발생한다")
    @Test
    void 구입_금액이_음수면_예외가_발생한다() {
        // given
        int purchaseAmount = -1000;

        // when & then
        assertThatThrownBy(() -> PurchaseAmountValidator.validate(purchaseAmount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ERROR_MESSAGE_PREFIX);
    }
}
