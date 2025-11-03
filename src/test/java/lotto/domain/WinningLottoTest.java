package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("당첨 로또 (WinningLotto)")
class WinningLottoTest {

    @Test
    @DisplayName("6개 번호가 모두 일치하면 1등으로 판단한다")
    void shouldReturnFirstRankWhenAllMatch() {
        WinningLotto winning = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThat(winning.match(lotto)).isEqualTo(Rank.FIRST);
    }

    @Test
    @DisplayName("5개 + 보너스 번호 일치 시 2등으로 판단한다")
    void shouldReturnSecondRankWhenFiveAndBonusMatch() {
        WinningLotto winning = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));

        assertThat(winning.match(lotto)).isEqualTo(Rank.SECOND);
    }

    @Test
    @DisplayName("5개 일치 시 3등으로 판단한다")
    void shouldReturnThirdRankWhenFiveMatch() {
        WinningLotto winning = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));

        assertThat(winning.match(lotto)).isEqualTo(Rank.THIRD);
    }
}
