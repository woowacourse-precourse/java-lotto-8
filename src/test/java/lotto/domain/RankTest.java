package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {
    @Test
    @DisplayName("등수 매핑 확인")
    void rank_mapping() {
        assertThat(Rank.from(6, false)).isEqualTo(Rank.FIRST);
        assertThat(Rank.from(5, true)).isEqualTo(Rank.SECOND);
        assertThat(Rank.from(5, false)).isEqualTo(Rank.THIRD);
        assertThat(Rank.from(4, false)).isEqualTo(Rank.FOURTH);
        assertThat(Rank.from(3, false)).isEqualTo(Rank.FIFTH);
        assertThat(Rank.from(2, false)).isEqualTo(Rank.MISS);
    }

    @Test
    @DisplayName("상금 값 확인")
    void prize_values() {
        assertThat(Rank.FIRST.prize()).isEqualTo(2_000_000_000L);
        assertThat(Rank.SECOND.prize()).isEqualTo(30_000_000L);
        assertThat(Rank.THIRD.prize()).isEqualTo(1_500_000L);
        assertThat(Rank.FOURTH.prize()).isEqualTo(50_000L);
        assertThat(Rank.FIFTH.prize()).isEqualTo(5_000L);
        assertThat(Rank.MISS.prize()).isEqualTo(0L);
    }
}


