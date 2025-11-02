package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {

    @Test
    @DisplayName("6개 일치 시 1등을 반환한다")
    void valueOf_6_Matches() {
        assertThat(Rank.valueOf(6, false)).isEqualTo(Rank.FIRST);
        assertThat(Rank.valueOf(6, true)).isEqualTo(Rank.FIRST); // 보너스와 무관하게 1등
    }

    @Test
    @DisplayName("5개 일치 및 보너스 일치 시 2등을 반환한다")
    void valueOf_5_Matches_With_Bonus() {
        assertThat(Rank.valueOf(5, true)).isEqualTo(Rank.SECOND);
    }

    @Test
    @DisplayName("5개 일치 및 보너스 불일치 시 3등을 반환한다")
    void valueOf_5_Matches_Without_Bonus() {
        assertThat(Rank.valueOf(5, false)).isEqualTo(Rank.THIRD);
    }

    @Test
    @DisplayName("4개 일치 시 4등을 반환한다")
    void valueOf_4_Matches() {
        assertThat(Rank.valueOf(4, false)).isEqualTo(Rank.FOURTH);
    }

    @Test
    @DisplayName("3개 일치 시 5등을 반환한다")
    void valueOf_3_Matches() {
        assertThat(Rank.valueOf(3, false)).isEqualTo(Rank.FIFTH);
    }

    @Test
    @DisplayName("2개 이하 일치 시 NONE(꽝)을 반환한다")
    void valueOf_2_Or_Less_Matches() {
        assertThat(Rank.valueOf(2, false)).isEqualTo(Rank.NONE);
        assertThat(Rank.valueOf(1, true)).isEqualTo(Rank.NONE);
        assertThat(Rank.valueOf(0, false)).isEqualTo(Rank.NONE);
    }
}
