package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("로또 등수 (Rank)")
class RankTest {

    @Test
    @DisplayName("6개 번호가 모두 일치하면 1등이다")
    void shouldReturnFirstWhenSixMatch() {
        assertThat(Rank.valueOf(6, false)).isEqualTo(Rank.FIRST);
    }

    @Test
    @DisplayName("5개 + 보너스 번호 일치면 2등이다")
    void shouldReturnSecondWhenFiveAndBonusMatch() {
        assertThat(Rank.valueOf(5, true)).isEqualTo(Rank.SECOND);
    }

    @Test
    @DisplayName("5개 일치면 3등이다")
    void shouldReturnThirdWhenFiveMatch() {
        assertThat(Rank.valueOf(5, false)).isEqualTo(Rank.THIRD);
    }

    @Test
    @DisplayName("4개 일치면 4등이다")
    void shouldReturnFourthWhenFourMatch() {
        assertThat(Rank.valueOf(4, false)).isEqualTo(Rank.FOURTH);
    }

    @Test
    @DisplayName("3개 일치면 5등이다")
    void shouldReturnFifthWhenThreeMatch() {
        assertThat(Rank.valueOf(3, false)).isEqualTo(Rank.FIFTH);
    }

    @Test
    @DisplayName("2개 이하 일치면 꽝(MISS)이다")
    void shouldReturnMissWhenUnderThreeMatch() {
        assertThat(Rank.valueOf(2, false)).isEqualTo(Rank.MISS);
    }
}
