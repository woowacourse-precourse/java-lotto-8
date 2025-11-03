package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AmountInputHandlerTest {
    private final AmountInputHandler handler = new AmountInputHandler();

    @DisplayName("1,000원 단위가 아니면 예외가 발생한다.")
    @Test
    void 천원_단위가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> handler.parseAndValidateAmount("1500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("음수면 예외가 발생한다.")
    @Test
    void 음수면_예외가_발생한다() {
        assertThatThrownBy(() -> handler.parseAndValidateAmount("-1000"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("숫자가 아니면 예외가 발생한다.")
    @Test
    void 숫자가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> handler.parseAndValidateAmount("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("유효한 금액으로 로또 개수를 계산할 수 있다.")
    @Test
    void 유효한_금액으로_로또_개수를_계산할_수_있다() {
        int count = handler.calculateLottoCount(8000);
        assertThat(count).isEqualTo(8);
    }

    @DisplayName("1,000원 단위의 금액은 유효하다.")
    @Test
    void 천원_단위의_금액은_유효하다() {
        int amount = handler.parseAndValidateAmount("5000");
        assertThat(amount).isEqualTo(5000);
    }
}

