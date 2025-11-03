package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoRankTest {

    @Test
    @DisplayName("6개 일치하면 1등이다")
    void valueOf_sixMatch_returnsFirst() {
        LottoRank rank = LottoRank.valueOf(6, false);
        assertThat(rank).isEqualTo(LottoRank.FIRST);
    }

    @Test
    @DisplayName("5개 일치하고 보너스가 일치하면 2등이다")
    void valueOf_fiveMatchWithBonus_returnsSecond() {
        LottoRank rank = LottoRank.valueOf(5, true);
        assertThat(rank).isEqualTo(LottoRank.SECOND);
    }

    @Test
    @DisplayName("5개 일치하고 보너스가 불일치하면 3등이다")
    void valueOf_fiveMatchWithoutBonus_returnsThird() {
        LottoRank rank = LottoRank.valueOf(5, false);
        assertThat(rank).isEqualTo(LottoRank.THIRD);
    }

    @Test
    @DisplayName("4개 일치하면 4등이다")
    void valueOf_fourMatch_returnsFourth() {
        LottoRank rank = LottoRank.valueOf(4, false);
        assertThat(rank).isEqualTo(LottoRank.FOURTH);
    }

    @Test
    @DisplayName("3개 일치하면 5등이다")
    void valueOf_threeMatch_returnsFifth() {
        LottoRank rank = LottoRank.valueOf(3, false);
        assertThat(rank).isEqualTo(LottoRank.FIFTH);
    }

    @Test
    @DisplayName("2개 이하 일치하면 당첨되지 않는다")
    void valueOf_twoOrLessMatch_returnsNone() {
        LottoRank rank = LottoRank.valueOf(2, false);
        assertThat(rank).isEqualTo(LottoRank.NONE);
    }

    @Test
    @DisplayName("1등 상금은 2,000,000,000원이다")
    void getPrizeMoney_first_returns2Billion() {
        assertThat(LottoRank.FIRST.getPrizeMoney()).isEqualTo(2_000_000_000);
    }

    @Test
    @DisplayName("2등 상금은 30,000,000원이다")
    void getPrizeMoney_second_returns30Million() {
        assertThat(LottoRank.SECOND.getPrizeMoney()).isEqualTo(30_000_000);
    }
}
