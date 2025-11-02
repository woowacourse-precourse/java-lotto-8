package lotto.Service;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class validateInputSimpleTest {

    @Test
    void validateNumber_숫자만_OK_숫자외_예외() {
        assertThatCode(() -> validateInput.validateNumber("123"))
                .doesNotThrowAnyException();

        assertThatThrownBy(() -> validateInput.validateNumber("1a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("숫자가 아닌 문자가 포함되어 있습니다.");
    }

    @Test
    void validateNull_null_공백_예외_정상_OK() {
        assertThatThrownBy(() -> validateInput.validateNull(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("값이 없습니다.");

        assertThatThrownBy(() -> validateInput.validateNull(" "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("값이 없습니다.");

        assertThatCode(() -> validateInput.validateNull("0"))
                .doesNotThrowAnyException();
    }

    @Test
    void validateThousand_배수_OK_아님_예외() {
        assertThatCode(() -> validateInput.validateThousand(2000))
                .doesNotThrowAnyException();

        assertThatThrownBy(() -> validateInput.validateThousand(1500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("금액이 1000으로 떨어져야 합니다. 다시 입력해 주세요.");
    }

    @Test
    void changeToInt_정상_OK_숫자아님_예외() {
        assertThat(validateInput.changeToInt("123")).isEqualTo(123);

        assertThatThrownBy(() -> validateInput.changeToInt("abc"))
                .isInstanceOf(NumberFormatException.class)
                .hasMessage("숫자 변환에 실패했습니다.");
    }
}
