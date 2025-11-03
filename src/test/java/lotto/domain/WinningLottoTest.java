package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

class WinningLottoTest {

    private final List<Integer> VALID_NUMBERS = List.of(1, 2, 3, 4, 5, 6);

    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @Test
    void createLottoByOutOfRange() {
        assertThatThrownBy(() -> new WinningLotto(VALID_NUMBERS, 46))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("보너스 번호는 1부터 45 사이의 숫자여야 합니다.");

        assertThatThrownBy(() -> new WinningLotto(VALID_NUMBERS, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void createLottoByDuplicatedBonusNumber() {
        assertThatThrownBy(() -> new WinningLotto(VALID_NUMBERS, 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }

    @Test
    @DisplayName("사용자 로또를 받아 등수를 정확히 계산한다")
    void calculateRank() {
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);

        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        assertThat(winningLotto.calculateRank(lotto1)).isEqualTo(Rank.FIRST);

        Lotto lotto2 = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        assertThat(winningLotto.calculateRank(lotto2)).isEqualTo(Rank.SECOND);

        Lotto lotto3 = new Lotto(List.of(1, 2, 3, 4, 5, 8));
        assertThat(winningLotto.calculateRank(lotto3)).isEqualTo(Rank.THIRD);
    }
}
