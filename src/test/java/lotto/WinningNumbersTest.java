package lotto;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningNumbersTest {

    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @Test
    void whenBonusNumberOutOfRange_thenThrowException() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThatThrownBy(() -> new WinningNumbers(winningLotto, 0))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> new WinningNumbers(winningLotto, 46))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void whenBonusNumberDuplicatesWinningNumbers_thenThrowException() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThatThrownBy(() -> new WinningNumbers(winningLotto, 6))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("6개 일치하면 1등이다.")
    @Test
    void whenSixNumbersMatch_thenFirstRank() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers winningNumbers = new WinningNumbers(winningLotto, 7);
        Lotto myLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        Rank rank = winningNumbers.match(myLotto);

        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @DisplayName("5개 일치하고 보너스 번호가 일치하면 2등이다.")
    @Test
    void whenFiveNumbersMatchAndBonusMatches_thenSecondRank() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers winningNumbers = new WinningNumbers(winningLotto, 7);
        Lotto myLotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));

        Rank rank = winningNumbers.match(myLotto);

        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @DisplayName("5개 일치하고 보너스 번호가 불일치하면 3등이다.")
    @Test
    void whenFiveNumbersMatchAndBonusNotMatch_thenThirdRank() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers winningNumbers = new WinningNumbers(winningLotto, 7);
        Lotto myLotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));

        Rank rank = winningNumbers.match(myLotto);

        assertThat(rank).isEqualTo(Rank.THIRD);
    }

    @DisplayName("일치하는 번호가 없으면 낙첨이다.")
    @Test
    void whenNoNumbersMatch_thenNone() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers winningNumbers = new WinningNumbers(winningLotto, 7);
        Lotto myLotto = new Lotto(List.of(10, 11, 12, 13, 14, 15));

        Rank rank = winningNumbers.match(myLotto);

        assertThat(rank).isEqualTo(Rank.NONE);
    }
}
