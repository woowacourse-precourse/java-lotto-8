package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThat;

class WinningLottoTest {

    @DisplayName("당첨로또 번호 객체를 생성할 수 있다.")
    @Test
    void 당첨로또_번호_객체를_생성할_수_있다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 8;
        assertThatCode(() -> new WinningLotto(lotto, bonusNumber))
                .doesNotThrowAnyException();
    }

    @DisplayName("당첨번호와 보너스번호는 중복될 수 없다.")
    @Test
    void 당첨번호와_보너스번호는_중복될_수_없다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 6;
        assertThatThrownBy(() -> new WinningLotto(lotto, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 1부터 45 범위를 벗어나면 예외가 발생한다")
    @Test
    void 보너스_번호가_범위를_벗어나면_예외가_발생한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThatThrownBy(() -> new WinningLotto(lotto, 0))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> new WinningLotto(lotto, 46))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구매한 로또와 당첨 번호를 비교하여 MatchResult를 반환한다")
    @Test
    void 구매한_로또와_당첨_번호를_비교한다() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);
        Lotto purchasedLotto = new Lotto(List.of(1, 2, 3, 10, 11, 12));

        MatchResult result = winningLotto.matchBonusNumber(purchasedLotto);

        assertThat(result.getMatchCount()).isEqualTo(3);
        assertThat(result.isBonusMatch()).isFalse();
    }

    @DisplayName("보너스 번호가 일치하는 경우를 확인한다")
    @Test
    void 보너스_번호가_일치하는_경우를_확인한다() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);
        Lotto purchasedLotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));

        MatchResult result = winningLotto.matchBonusNumber(purchasedLotto);

        assertThat(result.getMatchCount()).isEqualTo(5);
        assertThat(result.isBonusMatch()).isTrue();
    }
}