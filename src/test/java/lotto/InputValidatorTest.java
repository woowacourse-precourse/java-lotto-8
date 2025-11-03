package lotto;

import lotto.constants.ErrorMessage;
import lotto.util.InputValidator;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputValidatorTest {

    @Test
    void 구매금액_입력이_비어있으면_예외_발생() {
        // given
        String input = "";

        // when & then
        assertThatThrownBy(() -> InputValidator.validatePurchaseAmountFormat(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INPUT_IS_BLANK);
    }

    @Test
    void 구매금액_입력이_공백이면_예외_발생() {
        // given
        String input = "   ";

        // when & then
        assertThatThrownBy(() -> InputValidator.validatePurchaseAmountFormat(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INPUT_IS_BLANK);
    }

    @Test
    void 구매_금액에_문자가_있으면_예외_발생() {
        // given
        String input = "1000j";

        // when & then
        assertThatThrownBy(() -> InputValidator.validatePurchaseAmountFormat(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INPUT_NOT_NUMERIC);
    }

    @Test
    void 구매_금액이_문자열이면_예외_발생() {
        // given
        String input = "a*!";

        // when & then
        assertThatThrownBy(() -> InputValidator.validatePurchaseAmountFormat(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INPUT_NOT_NUMERIC);
    }

}