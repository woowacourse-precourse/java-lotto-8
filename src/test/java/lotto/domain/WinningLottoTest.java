package lotto.domain;

import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningLottoTest {

    @DisplayName("당첨 번호가 6개가 아니면 예외가 발생한다.")
    @Test
    void createByInvalidNumberCount() {
        assertThatThrownBy(() -> new WinningLotto("1,2,3,4,5", "7"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호에 숫자가 아닌 문자가 포함되어 있으면 예외가 발생한다.")
    @Test
    void createByNonNumeric() {
        assertThatThrownBy(() -> new WinningLotto("1,2,3,4,5,a", "7"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호에 1~45 범위를 벗어나는 숫자가 있으면 예외가 발생한다.")
    @Test
    void createByOutOfRangeNumber() {
        assertThatThrownBy(() -> new WinningLotto("1,2,3,4,5,46", "7"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void createByDuplicateNumbers() {
        assertThatThrownBy(() -> new WinningLotto("1,2,3,4,5,5", "7"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void createWithBonusNumberDuplicate() {
        // given
        String mainNumbers = "1,2,3,4,5,6";
        String bonusNumber = "6";

        // when & then
        assertThatThrownBy(() -> new WinningLotto(mainNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("주어진 로또와 비교하여 1등 결과를 반환한다.")
    @Test
    void calculateRank_firstPlace() {
        // given
        WinningLotto winningLotto = new WinningLotto("1,2,3,4,5,6", "7");
        Lotto userLotto = new Lotto(java.util.List.of(1, 2, 3, 4, 5, 6));

        // when
        Rank rank = winningLotto.calculateRank(userLotto);

        // then
        org.assertj.core.api.Assertions.assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @DisplayName("주어진 로또와 비교하여 2등 결과를 반환한다.")
    @Test
    void calculateRank_secondPlace() {
        WinningLotto winningLotto = new WinningLotto("1,2,3,4,5,6", "7");
        Lotto userLotto = new Lotto(java.util.List.of(1, 2, 3, 4, 5, 7));
        org.assertj.core.api.Assertions.assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(Rank.SECOND);
    }

    @DisplayName("주어진 로또와 비교하여 3등 결과를 반환한다.")
    @Test
    void calculateRank_thirdPlace() {
        WinningLotto winningLotto = new WinningLotto("1,2,3,4,5,6", "7");
        Lotto userLotto = new Lotto(java.util.List.of(1, 2, 3, 4, 5, 8));
        org.assertj.core.api.Assertions.assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(Rank.THIRD);
    }

    @DisplayName("주어진 로또와 비교하여 4등 결과를 반환한다.")
    @Test
    void calculateRank_fourthPlace() {
        WinningLotto winningLotto = new WinningLotto("1,2,3,4,5,6", "7");
        Lotto userLotto = new Lotto(java.util.List.of(1, 2, 3, 4, 8, 9));
        org.assertj.core.api.Assertions.assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("주어진 로또와 비교하여 5등 결과를 반환한다.")
    @Test
    void calculateRank_fifthPlace() {
        WinningLotto winningLotto = new WinningLotto("1,2,3,4,5,6", "7");
        Lotto userLotto = new Lotto(java.util.List.of(1, 2, 3, 8, 9, 10));
        org.assertj.core.api.Assertions.assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("주어진 로또와 비교하여 꽝 결과를 반환한다.")
    @Test
    void calculateRank_miss() {
        WinningLotto winningLotto = new WinningLotto("1,2,3,4,5,6", "7");
        Lotto userLotto = new Lotto(java.util.List.of(8, 9, 10, 11, 12, 13));
        org.assertj.core.api.Assertions.assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(Rank.MISS);
    }
}