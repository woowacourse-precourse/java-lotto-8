package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WinningLottoTest {
    @DisplayName("정상적인 당첨 번호와 보너스 번호로 WinningLotto를 생성할 수 있다.")
    @Test
    void 당첨_로또_생성_성공() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;

        assertDoesNotThrow(() -> new WinningLotto(winningNumbers, bonusNumber));
    }

    @DisplayName("보너스 번호가 1부터 45사이의 범위를 벗어나면 예외가 발생한다.")
    @Test
    void 보너스_번호가_1부터_45사이의_범위를_벗어나면_예외가_발생한다() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 0;

        assertThatThrownBy(() -> new WinningLotto(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복된 숫자면 예외가 발생한다.")
    @Test
    void 보너스_번호가_당첨_번호와_중복된_숫자면_예외가_발생한다() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 1;

        assertThatThrownBy(() -> new WinningLotto(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
