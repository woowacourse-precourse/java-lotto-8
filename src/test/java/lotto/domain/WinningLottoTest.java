package lotto.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class WinningLottoTest {

    @Test
    void 보너스번호가_당첨번호와_중복되면_예외가_발생한다() {
        assertThatThrownBy(() -> new WinningLotto(List.of(1,2,3,4,5,6), 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 일치하는_번호의_개수를_반환한다() {
        WinningLotto winning = new WinningLotto(List.of(1,2,3,4,5,6), 7);
        Lotto lotto = new Lotto(List.of(1,10,11,12,13,14));

        assertThat(winning.matchCount(lotto)).isEqualTo(1);
    }

    @Test
    void 로또가_보너스번호를_포함하면_true를_반환한다() {
        WinningLotto winning = new WinningLotto(List.of(1,2,3,4,5,6), 7);
        Lotto lotto = new Lotto(List.of(7,8,9,10,11,12));

        assertThat(winning.hasBonus(lotto)).isTrue();
    }
}
