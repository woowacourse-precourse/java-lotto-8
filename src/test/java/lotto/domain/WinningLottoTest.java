package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.common.exception.LottoException;
import org.junit.jupiter.api.Test;

class WinningLottoTest {

    @Test
    void 당첨_번호_객체_생성() {
        // given
        final Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        final LottoNumber bonusNumber = new LottoNumber(7);

        // when
        final WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        // then
        assertThat(winningLotto.getValue()).hasSize(6);
        assertThat(winningLotto.getBonusNumber()).isEqualTo(7);
    }

    @Test
    void 당첨_번호와_같은_로또_번호_갯수_확인() {
        // given
        final Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        final LottoNumber bonusNumber = new LottoNumber(7);

        final WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        // when
        final long matchCount = winningLotto.matchLottoCount(new Lotto(List.of(1, 2, 3, 4, 5, 6)));

        // then
        assertThat(matchCount).isEqualTo(6);
    }

    @Test
    void 로또에_보너스_번호_포함_확인() {
        // given
        final Lotto lotto = new Lotto(List.of(7, 12, 13, 14, 15, 16));
        final Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        final LottoNumber bonusNumber = new LottoNumber(7);

        final WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        // when
        final boolean hasBonusNumber = winningLotto.hasBonusNumber(lotto);

        // then
        assertThat(hasBonusNumber).isTrue();
    }

    @Test
    void 예외_당첨_번호와_보너스_번호가_중복인_경우() {
        // given
        final Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        final LottoNumber bonusNumber = new LottoNumber(1);

        // when & then
        assertThatThrownBy(() -> new WinningLotto(winningNumbers, bonusNumber))
                .isInstanceOf(LottoException.class)
                .hasMessageContaining("당첨 번호와 보너스 번호가 중복됩니다.");
    }
}