package lotto.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class RankTest {

    @DisplayName("번호 6개가 일치하면 1등에 당첨된다.")
    @Test
    void win_first() {
        Assertions.assertThat(Rank.valueOf(6, false)).isEqualTo(Rank.FIRST);
    }

    @DisplayName("번호 5개와 보너스 번호가 일치하면 2등에 당첨된다.")
    @Test
    void win_second() {
        Assertions.assertThat(Rank.valueOf(5, true)).isEqualTo(Rank.SECOND);
    }

    @DisplayName("번호 5개만 일치하면 3등에 당첨된다.")
    @Test
    void win_third() {
        Assertions.assertThat(Rank.valueOf(5, false)).isEqualTo(Rank.THIRD);
    }

    @DisplayName("번호 4개가 일치하면 4등에 당첨된다.")
    @Test
    void win_fourth() {
        Assertions.assertThat(Rank.valueOf(4, false)).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("번호 3개가 일치하면 5등에 당첨된다.")
    @Test
    void win_fifth() {
        Assertions.assertThat(Rank.valueOf(3, false)).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("번호 2개가 일치하면 꽝(MISS)이다.")
    @Test
    void win_miss_2_matches() {
        Assertions.assertThat(Rank.valueOf(2, false)).isEqualTo(Rank.MISS);
    }
}
