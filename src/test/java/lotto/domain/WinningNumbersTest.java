package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WinningNumbersTest {

    @DisplayName("당첨 번호와 보너스 번호를 전달하면 WinningNumbers 객체가 생성된다")
    @Test
    void 당첨_번호와_보너스번호를_전달하면_WinningNumbers_객체가_생성된다() {
        // Given
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7, winningLotto);

        // When
        WinningNumbers winningNumbers = new WinningNumbers(winningLotto, bonusNumber);

        // Then
        assertThat(winningNumbers.getSixWinNums()).isEqualTo(winningLotto);
        assertThat(winningNumbers.getBonusNumber()).isEqualTo(bonusNumber);
    }
}
