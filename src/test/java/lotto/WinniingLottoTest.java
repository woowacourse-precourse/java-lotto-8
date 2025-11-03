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
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        assertThatThrownBy(() -> new WinningLotto(winningLotto, 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("보너스 번호가 범위를 벗어나면 예외가 발생한다.")
    @Test
    void 보너스_번호가_범위를_벗어나면_예외가_발생한다() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        assertThatThrownBy(() -> new WinningLotto(winningLotto, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");

        assertThatThrownBy(() -> new WinningLotto(winningLotto, 46))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("로또와 당첨 번호를 올바르게 비교한다.")
    @Test
    void 로또와_당첨_번호를_올바르게_비교한다() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winning = new WinningLotto(winningLotto, 7);

        Lotto lotto = new Lotto(List.of(1, 2, 3, 10, 11, 12));
        LottoRank rank = winning.match(lotto);

        assertThat(rank).isEqualTo(LottoRank.FOURTH);
    }

    @DisplayName("로또와 당첨 번호, 보너스 번호를 올바르게 비교한다.")
    @Test
    void 로또와_당첨_번호_보너스_번호를_올바르게_비교한다() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winning = new WinningLotto(winningLotto, 7);

        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        LottoRank rank = winning.match(lotto);

        assertThat(rank).isEqualTo(LottoRank.SECOND);
    }

    @DisplayName("유효한 당첨 번호와 보너스 번호로 객체를 생성할 수 있다.")
    @Test
    void 유효한_당첨_번호와_보너스_번호로_객체를_생성할_수_있다() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winning = new WinningLotto(winningLotto, 7);

        assertThat(winning.getWinningNumbers()).hasSize(6);
        assertThat(winning.getBonusNumber()).isEqualTo(7);
    }
}