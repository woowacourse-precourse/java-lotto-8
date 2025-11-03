package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WinningNumbersTest {

    @Test
    @DisplayName("6개 일치하면 1등이다")
    void match_sixMatch_returnsFirst() {
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        LottoRank rank = winningNumbers.match(lotto);

        assertThat(rank).isEqualTo(LottoRank.FIRST);
    }

    @Test
    @DisplayName("5개 일치하고 보너스가 일치하면 2등이다")
    void match_fiveMatchWithBonus_returnsSecond() {
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));

        LottoRank rank = winningNumbers.match(lotto);

        assertThat(rank).isEqualTo(LottoRank.SECOND);
    }

    @Test
    @DisplayName("5개 일치하고 보너스가 불일치하면 3등이다")
    void match_fiveMatchWithoutBonus_returnsThird() {
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));

        LottoRank rank = winningNumbers.match(lotto);

        assertThat(rank).isEqualTo(LottoRank.THIRD);
    }

    @Test
    @DisplayName("4개 일치하면 4등이다")
    void match_fourMatch_returnsFourth() {
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 8, 9));

        LottoRank rank = winningNumbers.match(lotto);

        assertThat(rank).isEqualTo(LottoRank.FOURTH);
    }

    @Test
    @DisplayName("3개 일치하면 5등이다")
    void match_threeMatch_returnsFifth() {
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 8, 9, 10));

        LottoRank rank = winningNumbers.match(lotto);

        assertThat(rank).isEqualTo(LottoRank.FIFTH);
    }

    @Test
    @DisplayName("2개 이하 일치하면 당첨되지 않는다")
    void match_twoOrLessMatch_returnsNone() {
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(1, 2, 8, 9, 10, 11));

        LottoRank rank = winningNumbers.match(lotto);

        assertThat(rank).isEqualTo(LottoRank.NONE);
    }
}
