package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningNumbersTest {

    @DisplayName("쉼표로 구분된 6개의 숫자를 정상적으로 파싱한다.")
    @Test
    void 쉼표로_구분된_6개의_숫자를_정상적으로_파싱한다() {
        WinningNumbers winningNumbers = WinningNumbers.from("1,2,3,4,5,6");
        
        assertThat(winningNumbers).isNotNull();
    }

    @DisplayName("당첨 번호가 6개가 아니면 예외가 발생한다.")
    @Test
    void 당첨_번호가_6개가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> WinningNumbers.from("1,2,3,4,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("당첨 번호에 숫자가 아닌 값이 있으면 예외가 발생한다.")
    @Test
    void 당첨_번호에_숫자가_아닌_값이_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> WinningNumbers.from("1,2,3,4,5,a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("당첨 번호가 1부터 45 범위를 벗어나면 예외가 발생한다.")
    @Test
    void 당첨_번호가_1부터_45_범위를_벗어나면_예외가_발생한다() {
        assertThatThrownBy(() -> WinningNumbers.from("1,2,3,4,5,46"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("당첨 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 당첨_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> WinningNumbers.from("1,2,3,4,5,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}

