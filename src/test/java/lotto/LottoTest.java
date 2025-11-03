package lotto;

import lotto.domain.Rank;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호의 개수가 6개보다 적으면 예외가 발생한다")
    @Test
    void 로또_번호의_개수가_6개보다_적으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("로또 번호가 1보다 작으면 예외가 발생한다")
    @Test
    void 로또_번호가_1보다_작으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(0, 1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("로또 번호가 45보다 크면 예외가 발생한다")
    @Test
    void 로또_번호가_45보다_크면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("로또 번호가 정상 범위이면 생성된다")
    @Test
    void 로또_번호가_정상_범위이면_생성된다() {
        new Lotto(List.of(1, 2, 3, 4, 5, 45));
    }

    @DisplayName("당첨 번호와 일치하는 개수를 계산한다")
    @Test
    void 당첨_번호와_일치하는_개수를_계산한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 7, 8, 9));

        int matchCount = lotto.countMatch(winningLotto);

        assertThat(matchCount).isEqualTo(3);
    }

    @DisplayName("6개 번호가 일치하면 1등이다")
    @Test
    void 일치_6개는_1등() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;

        Rank rank = lotto.determineRank(winningLotto, bonusNumber);

        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @DisplayName("5개 번호 일치하고 보너스 번호가 일치하면 2등이다")
    @Test
    void 일치_5개_보너스_일치는_2등() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;

        Rank rank = lotto.determineRank(winningLotto, bonusNumber);

        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @DisplayName("5개 번호 일치하고 보너스 번호가 없으면 3등이다")
    @Test
    void 일치_5개_보너스_미일치는_3등() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;

        Rank rank = lotto.determineRank(winningLotto, bonusNumber);

        assertThat(rank).isEqualTo(Rank.THIRD);
    }

    @DisplayName("4개 번호가 일치하면 4등이다")
    @Test
    void 일치_4개는_4등() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 8, 9));
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;

        Rank rank = lotto.determineRank(winningLotto, bonusNumber);

        assertThat(rank).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("3개 번호가 일치하면 5등이다")
    @Test
    void 일치_3개는_5등() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 8, 9, 10));
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;

        Rank rank = lotto.determineRank(winningLotto, bonusNumber);

        assertThat(rank).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("2개 이하 번호가 일치하면 낙첨이다")
    @Test
    void 일치_2개_이하는_낙첨() {
        Lotto lotto = new Lotto(List.of(1, 2, 8, 9, 10, 11));
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;

        Rank rank = lotto.determineRank(winningLotto, bonusNumber);

        assertThat(rank).isEqualTo(Rank.NONE);
    }
}
