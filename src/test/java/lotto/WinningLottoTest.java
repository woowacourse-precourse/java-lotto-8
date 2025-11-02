package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningLottoTest {

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void 보너스_번호가_당첨_번호와_중복되면_예외가_발생한다() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThatThrownBy(() -> new WinningLotto(winningNumbers, 1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("6개 일치 시 1등으로 판정한다.")
    @Test
    void 여섯개_일치_시_1등으로_판정한다() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        Rank rank = winningLotto.match(userLotto);

        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @DisplayName("5개 일치하고 보너스 번호가 일치하면 2등으로 판정한다.")
    @Test
    void 다섯개_일치하고_보너스_번호가_일치하면_2등으로_판정한다() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));

        Rank rank = winningLotto.match(userLotto);

        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @DisplayName("5개 일치하고 보너스 번호가 불일치하면 3등으로 판정한다.")
    @Test
    void 다섯개_일치하고_보너스_번호가_불일치하면_3등으로_판정한다() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));

        Rank rank = winningLotto.match(userLotto);

        assertThat(rank).isEqualTo(Rank.THIRD);
    }
}