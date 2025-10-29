package validate;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import lotto.validate.Input.InputValidator;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputValidatorTest {

    private final InputValidator inputValidator = new InputValidator();

    @DisplayName("사용자 입력이 비어있으면 예외가 발생한다.")
    @Test
    void 사용자_입력이_비어있으면_예외가_발생한다(){
        assertThatThrownBy(() -> inputValidator.validate(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("인수 값이 null인 경우 예외가 발생한다.")
    @Test
    void 인수_값이_null인_경우_예외가_발생한다(){
        assertThatThrownBy(() -> inputValidator.validate(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("숫자와 구분기호 이외의 문자가 입력된 경우 예외가 발생한다.")
    @Test
    void 숫자와_구분기호_이외의_문자가_입력된_경우_예외가_발생한다(){
        assertThatThrownBy(() -> inputValidator.validate("1,2,3,5&6"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}