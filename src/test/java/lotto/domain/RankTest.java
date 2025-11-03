package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {

    @DisplayName("6개 번호가 일치하면 1등이다.")
    @Test
    void valueOf_6_matches() {
        // given
        int matchCount = 6;
        boolean bonusMatch = false;

        // when
        Rank rank = Rank.valueOf(matchCount, bonusMatch);

        // then
        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @DisplayName("5개 번호와 보너스 번호가 일치하면 2등이다.")
    @Test
    void valueOf_5_matches_with_bonus() {
        // given
        int matchCount = 5;
        boolean bonusMatch = true;

        // when
        Rank rank = Rank.valueOf(matchCount, bonusMatch);

        // then
        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @DisplayName("5개 번호가 일치하면 3등이다.")
    @Testㅋ
    void valueOf_5_matches() {
        assertThat(Rank.valueOf(5, false)).isEqualTo(Rank.THIRD);
    }

    @DisplayName("4개 번호가 일치하면 4등이다.")
    @Test
    void valueOf_4_matches() {
        assertThat(Rank.valueOf(4, false)).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("3개 번호가 일치하면 5등이다.")
    @Test
    void valueOf_3_matches() {
        assertThat(Rank.valueOf(3, false)).isEqualTo(Rank.FIFTH);
    }
}
