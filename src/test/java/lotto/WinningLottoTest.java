package lotto;

import lotto.domain.Lotto;
import lotto.domain.WinningLotto;
import lotto.domain.WinningResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningLottoTest {

    @DisplayName("당첨 번호가 6개가 아니면 예외가 발생한다.")
    @Test
    void 당첨_번호가_6개가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> new WinningLotto(List.of(1, 2, 3, 4, 5), 7))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new WinningLotto(List.of(1, 2, 3, 4, 5, 6, 7), 8))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 당첨_번호에_중복이_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new WinningLotto(List.of(1, 2, 3, 4, 5, 5), 7))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @Test
    void 당첨_번호가_범위를_벗어나면_예외가_발생한다() {
        assertThatThrownBy(() -> new WinningLotto(List.of(0, 2, 3, 4, 5, 6), 7))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> new WinningLotto(List.of(1, 2, 3, 4, 5, 46), 7))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @Test
    void 보너스_번호가_범위를_벗어나면_예외가_발생한다() {
        assertThatThrownBy(() -> new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 46))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void 보너스_번호가_당첨_번호와_중복되면_예외가_발생한다() {
        assertThatThrownBy(() -> new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 6))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("정상적인 당첨 번호와 보너스 번호로 생성되면 예외가 발생하지 않는다.")
    @Test
    void 정상적인_당첨번호와_보너스번호는_정상_생성된다() {
        assertThatCode(() -> new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7))
                .doesNotThrowAnyException();
    }

    @DisplayName("로또 한 장에 대해 일치 개수와 보너스 여부에 따라 올바른 등수가 계산된다.")
    @Test
    void 당첨_결과_계산() {
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);

        Lotto threeMatch = new Lotto(List.of(1, 2, 3, 10, 11, 12));
        Lotto fourMatch = new Lotto(List.of(1, 2, 3, 4, 10, 11));
        Lotto fiveMatch = new Lotto(List.of(1, 2, 3, 4, 5, 10));
        Lotto fiveBonusMatch = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        Lotto sixMatch = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto miss = new Lotto(List.of(10, 11, 12, 13, 14, 15));

        assertThat(winningLotto.calculateWinningResult(threeMatch)).isEqualTo(WinningResult.THREE);
        assertThat(winningLotto.calculateWinningResult(fourMatch)).isEqualTo(WinningResult.FOUR);
        assertThat(winningLotto.calculateWinningResult(fiveMatch)).isEqualTo(WinningResult.FIVE);
        assertThat(winningLotto.calculateWinningResult(fiveBonusMatch)).isEqualTo(WinningResult.FIVE_BONUS);
        assertThat(winningLotto.calculateWinningResult(sixMatch)).isEqualTo(WinningResult.SIX);
        assertThat(winningLotto.calculateWinningResult(miss)).isEqualTo(WinningResult.MISS);
    }
}