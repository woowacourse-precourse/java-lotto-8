package lotto;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningLottoTest {

    private WinningLotto winningLotto;

    @BeforeEach
    void setUp() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;
        winningLotto = new WinningLotto(winningNumbers, bonusNumber);
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void createWinningLottoWithDuplicatedBonusNumber() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        assertThatThrownBy(() -> new WinningLotto(winningNumbers, 6))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("6개 번호가 모두 일치하면 1등을 반환한다.")
    void calculateRank_firstPlace() {
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(Rank.FIRST);
    }

    @Test
    @DisplayName("5개 번호와 보너스 번호가 일치하면 2등을 반환한다.")
    void calculateRank_secondPlace() {
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(Rank.SECOND);
    }

    @Test
    @DisplayName("5개 번호가 일치하고 보너스 번호가 틀리면 3등을 반환한다.")
    void calculateRank_thirdPlace() {
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));
        assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(Rank.THIRD);
    }

    @Test
    @DisplayName("4개 번호가 일치하면 4등을 반환한다.")
    void calculateRank_fourthPlace() {
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 4, 8, 9));
        assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(Rank.FOURTH);
    }

    @Test
    @DisplayName("3개 번호가 일치하면 5등을 반환한다.")
    void calculateRank_fifthPlace() {
        Lotto userLotto = new Lotto(List.of(1, 2, 3, 8, 9, 10));
        assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(Rank.FIFTH);
    }

    @Test
    @DisplayName("2개 이하의 번호가 일치하면 MISS를 반환한다.")
    void calculateRank_miss() {
        Lotto userLotto = new Lotto(List.of(1, 2, 8, 9, 10, 11));
        assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(Rank.MISS);
    }
}