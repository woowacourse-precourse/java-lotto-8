package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningLottoTest {

    @DisplayName("보너스 번호가 1보다 작으면 예외가 발생한다.")
    @Test
    void 보너스_번호가_1보다_작으면_예외가_발생한다() {
        assertThatThrownBy(() -> new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 0))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 45보다 크면 예외가 발생한다.")
    @Test
    void 보너스_번호가_45보다_크면_예외가_발생한다() {
        assertThatThrownBy(() -> new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 46))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void 보너스_번호가_당첨_번호와_중복되면_예외가_발생한다() {
        assertThatThrownBy(() -> new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 6))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("3개 일치하면 5등으로 판정한다.")
    @Test
    void 세개_일치하면_5등으로_판정한다() {
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 10, 11, 12));

        LottoResult result = winningLotto.determineRank(userLotto);

        assertThat(result).isEqualTo(LottoResult.FIFTH);
    }

    @DisplayName("4개 일치하면 4등으로 판정한다.")
    @Test
    void 네개_일치하면_4등으로_판정한다() {
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 10, 11));

        LottoResult result = winningLotto.determineRank(userLotto);

        assertThat(result).isEqualTo(LottoResult.FOURTH);
    }

    @DisplayName("5개 일치하면 3등으로 판정한다.")
    @Test
    void 다섯개_일치하면_3등으로_판정한다() {
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 10));

        LottoResult result = winningLotto.determineRank(userLotto);

        assertThat(result).isEqualTo(LottoResult.THIRD);
    }

    @DisplayName("5개 일치하고 보너스 번호가 일치하면 2등으로 판정한다.")
    @Test
    void 다섯개_일치하고_보너스_일치하면_2등으로_판정한다() {
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));

        LottoResult result = winningLotto.determineRank(userLotto);

        assertThat(result).isEqualTo(LottoResult.SECOND);
    }

    @DisplayName("6개 일치하면 1등으로 판정한다.")
    @Test
    void 여섯개_일치하면_1등으로_판정한다() {
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        LottoResult result = winningLotto.determineRank(userLotto);

        assertThat(result).isEqualTo(LottoResult.FIRST);
    }

    @DisplayName("2개 이하 일치하면 당첨되지 않는다.")
    @Test
    void 두개_이하_일치하면_당첨되지_않는다() {
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 10, 11, 12, 13));

        LottoResult result = winningLotto.determineRank(userLotto);

        assertThat(result).isNull();
    }
}
