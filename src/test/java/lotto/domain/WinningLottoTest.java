package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class WinningLottoTest {

    @Test
    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외")
    void bonus_out_of_range() {
        Lotto winning = new Lotto(java.util.List.of(1, 2, 3, 4, 5, 6));
        assertThatThrownBy(() -> new WinningLotto(winning, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1부터 45 사이");
        assertThatThrownBy(() -> new WinningLotto(winning, 46))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1부터 45 사이");
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복이면 예외")
    void bonus_duplicate_with_winning() {
        Lotto winning = new Lotto(java.util.List.of(1, 2, 3, 4, 5, 6));
        assertThatThrownBy(() -> new WinningLotto(winning, 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("보너스 번호가 당첨 번호와 중복");
    }

    @Test
    @DisplayName("등수 판정: 1등, 2등, 3등, 4등, 5등, 꽝")
    void prize_judgement() {
        Lotto winningNums = new Lotto(java.util.List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winning = new WinningLotto(winningNums, 7);

        assertThat(winning.check(new Lotto(java.util.List.of(1, 2, 3, 4, 5, 6)))).isEqualTo(Prize.FIRST);
        assertThat(winning.check(new Lotto(java.util.List.of(1, 2, 3, 4, 5, 7)))).isEqualTo(Prize.SECOND);
        assertThat(winning.check(new Lotto(java.util.List.of(1, 2, 3, 4, 5, 8)))).isEqualTo(Prize.THIRD);
        assertThat(winning.check(new Lotto(java.util.List.of(1, 2, 3, 4, 9, 10)))).isEqualTo(Prize.FOURTH);
        assertThat(winning.check(new Lotto(java.util.List.of(1, 2, 3, 11, 12, 13)))).isEqualTo(Prize.FIFTH);
        assertThat(winning.check(new Lotto(java.util.List.of(1, 2, 11, 12, 13, 14)))).isEqualTo(Prize.MISS);
    }
}
