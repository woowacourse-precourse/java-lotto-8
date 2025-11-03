package lotto;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningLottoTest {

    @Test
    void 보너스_번호가_당첨_번호와_중복되면_예외가_발생한다() {
        // given
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 6;

        // when & then
        assertThatThrownBy(() -> new WinningLotto(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 보너스_번호가_범위를_벗어나면_예외가_발생한다() {
        // given
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 46;

        // when & then
        assertThatThrownBy(() -> new WinningLotto(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void calculateRank가_1등을_정확히_반환한다() {
        // given
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when
        Rank rank = winningLotto.calculateRank(userLotto);

        // then
        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @Test
    void calculateRank가_2등을_정확히_반환한다() {
        // given
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));

        // when
        Rank rank = winningLotto.calculateRank(userLotto);

        // then
        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @Test
    void calculateRank가_3등을_정확히_반환한다() {
        // given
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));

        // when
        Rank rank = winningLotto.calculateRank(userLotto);

        // then
        assertThat(rank).isEqualTo(Rank.THIRD);
    }

    @Test
    void calculateRank가_5등을_정확히_반환한다() {
        // given
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 10, 11, 12));

        // when
        Rank rank = winningLotto.calculateRank(userLotto);

        // then
        assertThat(rank).isEqualTo(Rank.FIFTH);
    }

    @Test
    void calculateRank가_MISS를_정확히_반환한다() {
        // given
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 10, 11, 12, 13)); // 2개 일치

        // when
        Rank rank = winningLotto.calculateRank(userLotto);

        // then
        assertThat(rank).isEqualTo(Rank.MISS);
    }
}