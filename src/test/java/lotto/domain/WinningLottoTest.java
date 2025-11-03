package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WinningLottoTest {

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void createWinningLottoWithDuplicatedBonus() {
        Lotto winningNumbers = new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 5, 6)));
        int bonusNumber = 6;

        assertThatThrownBy(() -> new WinningLotto(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(WinningLotto.ERROR_DUPLICATE_BONUS);
    }

    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @Test
    void createWinningLottoWithInvalidBonusRange() {
        Lotto winningNumbers = new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 5, 6)));
        int bonusNumber = 46;

        assertThatThrownBy(() -> new WinningLotto(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(WinningLotto.ERROR_INVALID_BONUS_RANGE);
    }
}