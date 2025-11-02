package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningLottoTest {

    @DisplayName("당첨 번호와 6개 일치하면 1등이다")
    @Test
    void 일등_당첨() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);

        Lotto myLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Rank rank = winningLotto.match(myLotto);

        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @DisplayName("당첨 번호와 5개 일치하고 보너스 일치하면 2등이다")
    @Test
    void 이등_당첨() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);

        Lotto myLotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        Rank rank = winningLotto.match(myLotto);

        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @DisplayName("당첨 번호와 5개 일치하고 보너스 불일치하면 3등이다")
    @Test
    void 삼등_당첨() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);

        Lotto myLotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));
        Rank rank = winningLotto.match(myLotto);

        assertThat(rank).isEqualTo(Rank.THIRD);
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다")
    @Test
    void 보너스_중복_예외() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThatThrownBy(() -> new WinningLotto(winningNumbers, 6))
                .isInstanceOf(IllegalArgumentException.class);
    }
}