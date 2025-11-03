package lotto;

import lotto.domain.Rank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class RankTest {

    @DisplayName("등수 판정: 6개 일치면 1등")
    @Test
    void rank_first() {
        assertThat(Rank.of(6, false)).isEqualTo(Rank.FIRST);
    }

    @DisplayName("등수 판정: 5개 + 보너스면 2등")
    @Test
    void rank_second() {
        assertThat(Rank.of(5, true)).isEqualTo(Rank.SECOND);
    }

    @DisplayName("등수 판정: 5개만 일치면 3등")
    @Test
    void rank_third() {
        assertThat(Rank.of(5, false)).isEqualTo(Rank.THIRD);
    }

    @DisplayName("등수 판정: 4개 일치면 4등")
    @Test
    void rank_fourth() {
        assertThat(Rank.of(4, false)).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("등수 판정: 3개 일치면 5등")
    @Test
    void rank_fifth() {
        assertThat(Rank.of(3, false)).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("등수 판정: 2개 이하는 낙첨(null)")
    @Test
    void rank_none() {
        assertThat(Rank.of(2, false)).isNull();
        assertThat(Rank.of(0, false)).isNull();
    }
}
