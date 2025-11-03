package lotto;

import lotto.constants.ErrorMessage;
import lotto.util.InputValidator;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatCode;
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

    @Test
    void 당첨번호_입력이_비어있으면_예외_발생() {
        // given
        String input = "";

        // when & then
        assertThatThrownBy(() -> InputValidator.validateWinningNumbersFormat(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INPUT_IS_BLANK);
    }

    @Test
    void 당첨번호에_중복_쉼표가_있으면_예외_발생() {
        // given
        String input = "1,2,,3,4,5";

        // when & then
        assertThatThrownBy(() -> InputValidator.validateWinningNumbersFormat(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.WINNING_NUMBERS_INVALID_FORMAT);
    }

    @Test
    void 당첨번호가_쉼표로_끝나면_예외_발생() {
        // given
        String input = "1,2,3,4,5,";

        // when & then
        assertThatThrownBy(() -> InputValidator.validateWinningNumbersFormat(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.WINNING_NUMBERS_INVALID_FORMAT);
    }

    @Test
    void 당첨번호에_문자가_있으면_예외_발생() {
        // given
        String input = "1,2,3,4,5,a";

        // when & then
        assertThatThrownBy(() -> InputValidator.validateWinningNumbersFormat(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INPUT_NOT_NUMERIC);
    }

    @Test
    void 당첨번호가_정상_형식이면_통과() {
        // given
        String input = "1,2,3,4,5,6";

        // when & then
        assertThatCode(() -> InputValidator.validateWinningNumbersFormat(input))
                .doesNotThrowAnyException();
    }

    @Test
    void 당첨번호에_공백이_있어도_정상_통과() {
        // given
        String input = "1, 2, 3, 4, 5, 6";

        // when & then
        assertThatCode(() -> InputValidator.validateWinningNumbersFormat(input))
                .doesNotThrowAnyException();
    }

    @Test
    void 보너스번호_입력이_비어있으면_예외_발생() {
        // given
        String input = "";

        // when & then
        assertThatThrownBy(() -> InputValidator.validateBonusNumberFormat(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INPUT_IS_BLANK);
    }

    @Test
    void 보너스번호에_문자가_있으면_예외_발생() {
        // given
        String input = "7a";

        // when & then
        assertThatThrownBy(() -> InputValidator.validateBonusNumberFormat(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INPUT_NOT_NUMERIC);
    }

    @Test
    void 보너스번호가_정상_형식이면_통과() {
        // given
        String input = "45";

        // when & then
        assertThatCode(() -> InputValidator.validateBonusNumberFormat(input))
                .doesNotThrowAnyException();
    }

}