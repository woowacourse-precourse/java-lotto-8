package lotto.validate.input;

import lotto.validate.Input.InputValidator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputValidatorTest {

    private final InputValidator inputValidator = new InputValidator();

    @DisplayName("당첨 번호가 비어있으면 예외가 발생한다.")
    @Test
    void 사용자_입력이_비어있으면_예외가_발생한다() {
        assertThatThrownBy(() -> inputValidator.winnerNumberValidate(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호가 null인 경우 예외가 발생한다.")
    @Test
    void 인수_값이_null인_경우_예외가_발생한다() {
        assertThatThrownBy(() -> inputValidator.winnerNumberValidate(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호에 숫자와 구분기호 이외의 문자가 입력된 경우 예외가 발생한다.")
    @Test
    void 숫자와_구분기호_이외의_문자가_입력된_경우_예외가_발생한다() {
        assertThatThrownBy(() -> inputValidator.winnerNumberValidate("1,2,3,5&6"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구입 금액에 숫자 이외에 문자가 들어가면 예외가 발생한다")
    @Test
    void 구입_금액에_숫자_이외에_문자가_들어가면_예외가_발생한다() {
        assertThatThrownBy(() -> inputValidator.buyAmountValidate("1-"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구입 금액 숫자 사이에 공백에 들어가면 예외가 발생한다")
    @Test
    void 구입_금액_숫자_사이에_공백에_들어가면_예외가_발생한다() {
        assertThatThrownBy(() -> inputValidator.buyAmountValidate("1 00 00"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}