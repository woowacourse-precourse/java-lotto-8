package lotto.domain;

import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


public class WinningLottoTest {

    private final Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    void bonusNumberDuplication() {
        int bonusNumber = 6; // 중복

        assertThatThrownBy(() -> new WinningLotto(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }

    @Test
    @DisplayName("보너스 번호가 1-45 범위를 벗어나면 예외가 발생한다.")
    void bonusNumberOutOfRange() {
        int bonusNumber = 46; // 범위 초과

        assertThatThrownBy(() -> new WinningLotto(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @Test
    @DisplayName("로또와 당첨 번호를 비교하여 정확한 Rank를 반환한다.")
    void calculateRank() {
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7); // 보너스 7

        Lotto lotto2nd = new Lotto(List.of(1, 2, 3, 4, 5, 7)); // 2등
        Lotto lotto3rd = new Lotto(List.of(1, 2, 3, 4, 5, 8)); // 3등

        assertThat(winningLotto.calculateRank(lotto2nd)).isEqualTo(Rank.SECOND);
        assertThat(winningLotto.calculateRank(lotto3rd)).isEqualTo(Rank.THIRD);
    }
}
