package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningNumbersInputHandlerTest {
    private final WinningNumbersInputHandler handler = new WinningNumbersInputHandler();

    @DisplayName("유효한 당첨 번호를 파싱할 수 있다.")
    @Test
    void 유효한_당첨_번호를_파싱할_수_있다() {
        Lotto lotto = handler.parseAndValidate("1,2,3,4,5,6");
        assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("공백이 포함된 번호를 파싱할 수 있다.")
    @Test
    void 공백이_포함된_번호를_파싱할_수_있다() {
        Lotto lotto = handler.parseAndValidate("1, 2, 3, 4, 5, 6");
        assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("숫자가 아닌 입력이면 예외가 발생한다.")
    @Test
    void 숫자가_아닌_입력이면_예외가_발생한다() {
        assertThatThrownBy(() -> handler.parseAndValidate("1,2,3,4,5,abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("6개가 아닌 번호 개수면 예외가 발생한다.")
    @Test
    void 여섯개가_아닌_번호_개수면_예외가_발생한다() {
        assertThatThrownBy(() -> handler.parseAndValidate("1,2,3,4,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("범위를 벗어난 번호면 예외가 발생한다.")
    @Test
    void 범위를_벗어난_번호면_예외가_발생한다() {
        assertThatThrownBy(() -> handler.parseAndValidate("1,2,3,4,5,46"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("중복된 번호면 예외가 발생한다.")
    @Test
    void 중복된_번호면_예외가_발생한다() {
        assertThatThrownBy(() -> handler.parseAndValidate("1,2,3,4,5,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}

