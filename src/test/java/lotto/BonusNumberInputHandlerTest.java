package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BonusNumberInputHandlerTest {
    private final BonusNumberInputHandler handler = new BonusNumberInputHandler();

    @DisplayName("유효한 보너스 번호를 파싱할 수 있다.")
    @Test
    void 유효한_보너스_번호를_파싱할_수_있다() {
        int bonusNumber = handler.parseAndValidate("7");
        assertThat(bonusNumber).isEqualTo(7);
    }

    @DisplayName("공백이 포함된 번호를 파싱할 수 있다.")
    @Test
    void 공백이_포함된_번호를_파싱할_수_있다() {
        int bonusNumber = handler.parseAndValidate(" 7 ");
        assertThat(bonusNumber).isEqualTo(7);
    }

    @DisplayName("숫자가 아닌 입력이면 예외가 발생한다.")
    @Test
    void 숫자가_아닌_입력이면_예외가_발생한다() {
        assertThatThrownBy(() -> handler.parseAndValidate("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("범위를 벗어난 번호면 예외가 발생한다.")
    @Test
    void 범위를_벗어난_번호면_예외가_발생한다() {
        assertThatThrownBy(() -> handler.parseAndValidate("0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");

        assertThatThrownBy(() -> handler.parseAndValidate("46"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("1부터 45 사이의 번호는 유효하다.")
    @Test
    void 일부터_사십오_사이의_번호는_유효하다() {
        assertThat(handler.parseAndValidate("1")).isEqualTo(1);
        assertThat(handler.parseAndValidate("45")).isEqualTo(45);
        assertThat(handler.parseAndValidate("22")).isEqualTo(22);
    }
}

