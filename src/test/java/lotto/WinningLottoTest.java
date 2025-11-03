package lotto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


public class WinningLottoTest {

    private Lotto winningNumbers;

    @BeforeEach
    void setUp() {
        winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void 보너스_번호와_당첨_번호들은_중복될_수_없다() {
        int bonusNumber = 6;

        assertThatThrownBy(() -> new WinningLotto(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.BONUS_DUPLICATE.getMessage());
    }

    @DisplayName("보너스 번호는 1~45 범위가 아니면 예외가 발생한다.")
    @Test
    void 보너스_번호의_범위가_벗어나면_예외가_발생한다() {
        assertThatThrownBy(() -> WinningLotto.validateBonusNumber("46", winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.NUMBER_OUT_OF_RANGE.getMessage());
    }

    @DisplayName("보너스 번호가 숫자가 아니면 예외가 발생한다.")
    @Test
    void 보너스_번호가_숫자_형식이_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> WinningLotto.validateBonusNumber("a", winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.NUMBERS_NOT_NUMERIC.getMessage());
    }

    @DisplayName("번호 6개가 일치하면 1등에 당첨된다.")
    @Test
    void 일등_로또_당첨() {
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(Rank.FIRST);
    }

    @DisplayName("번호 5개와 보너스 번호가 일치하면 2등에 당첨된다.")
    @Test
    void 이등_로또_당첨() {
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(Rank.SECOND);
    }

    @DisplayName("번호 5개만 일치하면 3등에 당첨된다.")
    @Test
    void 삼등_로또_당첨() {
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));
        assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(Rank.THIRD);
    }

    @DisplayName("번호 4개가 일치하면 4등에 당첨된다.")
    @Test
    void 사등_로또_당첨() {
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 44, 45));
        assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(Rank.FOURTH);
    }


    @DisplayName("번호 3개가 일치하면 5등에 당첨된다.")
    @Test
    void 오등_로또_당첨() {
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 43, 44, 45));
        assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("번호 2개 이하로 일치하면 당첨되지 않는다.")
    @Test
    void 낙첨() {
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);
        Lotto userLotto = new Lotto(List.of(1, 2, 42, 43, 44, 45));
        assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(Rank.NONE);
    }
}
