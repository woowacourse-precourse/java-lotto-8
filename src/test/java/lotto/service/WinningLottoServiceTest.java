package lotto.service;

import java.util.List;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

public class WinningLottoServiceTest {
    private static final Lotto LOTTO_NUMBERS_VALID = new Lotto(List.of(1, 2, 3, 4, 5, 6));
    private static final Lotto FIRST_WINNING_LOTTO_NUMBERS = new Lotto(List.of(1, 2, 3, 4, 5, 6));
    private static final Lotto SECOND_WINNING_LOTTO_NUMBERS = new Lotto(List.of(1, 2, 3, 4, 5, 7));
    private static final Lotto THIRD_WINNING_LOTTO_NUMBERS = new Lotto(List.of(1, 2, 3, 4, 5, 45));
    private static final Lotto FOURTH_WINNING_LOTTO_NUMBERS = new Lotto(List.of(1, 2, 3, 4, 44, 45));
    private static final Lotto FIFTH_WINNING_LOTTO_NUMBERS = new Lotto(List.of(1, 2, 3, 43, 44, 45));
    private static final Lotto MISS_LOTTO_NUMBERS = new Lotto(List.of(1, 2, 42, 43, 44, 45));
    private static final BonusNumber BONUS_NUMBER_VALID = new BonusNumber(7);

    private final WinningLottoService winningLottoService = new WinningLottoService();

    @Test
    @DisplayName("6개 로또 번호가 모두 일치하면 1등이다.")
    void winningLotto_matchesSixNumbers_returnsFirstRank() {
        // given
        WinningLotto winningLotto = winningLottoService.createWinningLotto(LOTTO_NUMBERS_VALID,BONUS_NUMBER_VALID);
        // when
        Rank rank = winningLotto.calculateRank(FIRST_WINNING_LOTTO_NUMBERS);
        // then
        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @Test
    @DisplayName("5개 로또 번호와 보너스 번호가 일치하면 2등이다.")
    void winningLotto_matchesFiveNumbersAndBonus_returnsSecondRank() {
        // given
        WinningLotto winningLotto = winningLottoService.createWinningLotto(LOTTO_NUMBERS_VALID,BONUS_NUMBER_VALID);
        // when
        Rank rank = winningLotto.calculateRank(SECOND_WINNING_LOTTO_NUMBERS);
        // then
        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @Test
    @DisplayName("5개 로또 번호가 일치하면 3등이다.")
    void winningLotto_matchesFiveNumbersOnly_returnsThirdRank() {
        // given
        WinningLotto winningLotto = winningLottoService.createWinningLotto(LOTTO_NUMBERS_VALID,BONUS_NUMBER_VALID);
        // when
        Rank rank = winningLotto.calculateRank(THIRD_WINNING_LOTTO_NUMBERS);
        // then
        assertThat(rank).isEqualTo(Rank.THIRD);
    }

    @Test
    @DisplayName("4개 로또 번호가 일치하면 4등이다.")
    void winningLotto_matchesFourNumbers_returnsFourthRank() {
        // given
        WinningLotto winningLotto = winningLottoService.createWinningLotto(LOTTO_NUMBERS_VALID,BONUS_NUMBER_VALID);
        // when
        Rank rank = winningLotto.calculateRank(FOURTH_WINNING_LOTTO_NUMBERS);
        // then
        assertThat(rank).isEqualTo(Rank.FOURTH);
    }

    @Test
    @DisplayName("3개 로또 번호가 일치하면 5등이다.")
    void winningLotto_matchesThreeNumbers_returnsFifthRank() {
        // given
        WinningLotto winningLotto = winningLottoService.createWinningLotto(LOTTO_NUMBERS_VALID,BONUS_NUMBER_VALID);
        // when
        Rank rank = winningLotto.calculateRank(FIFTH_WINNING_LOTTO_NUMBERS);
        // then
        assertThat(rank).isEqualTo(Rank.FIFTH);
    }

    @Test
    @DisplayName("2개 이하로 일치하면 미당첨이다.")
    void winningLotto_matchesLessThanThreeNumbers_returnsMiss() {
        // given
        WinningLotto winningLotto = winningLottoService.createWinningLotto(LOTTO_NUMBERS_VALID,BONUS_NUMBER_VALID);
        // when
        Rank rank = winningLotto.calculateRank(MISS_LOTTO_NUMBERS);
        // then
        assertThat(rank).isEqualTo(Rank.MISS);
    }

}
