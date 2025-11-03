package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class RankTest {

    @Test
    @DisplayName("일치 6개면 1등이며 상금은 2,000,000,000원")
    void firstPrize() {
        Rank rank = Rank.of(6, false);
        assertThat(rank).isEqualTo(Rank.FIRST);
        assertThat(rank.getPrize()).isEqualTo(2_000_000_000L);
        assertThat(rank.getMatchCount()).isEqualTo(6);
    }

    @Test
    @DisplayName("일치 5개+보너스면 2등이며 상금은 30,000,000원")
    void secondPrize() {
        Rank rank = Rank.of(5, true);
        assertThat(rank).isEqualTo(Rank.SECOND);
        assertThat(rank.getPrize()).isEqualTo(30_000_000L);
        assertThat(rank.getMatchCount()).isEqualTo(5);
    }

    @Test
    @DisplayName("일치 5개(보너스X)는 3등이며 상금은 1,500,000원")
    void thirdPrize() {
        Rank rank = Rank.of(5, false);
        assertThat(rank).isEqualTo(Rank.THIRD);
        assertThat(rank.getPrize()).isEqualTo(1_500_000L);
        assertThat(rank.getMatchCount()).isEqualTo(5);
    }

    @Test
    @DisplayName("일치 4개는 4등(50,000원), 3개는 5등(5,000원)")
    void fourthAndFifthPrize() {
        assertThat(Rank.of(4, false)).isEqualTo(Rank.FOURTH);
        assertThat(Rank.of(4, false).getPrize()).isEqualTo(50_000L);

        assertThat(Rank.of(3, false)).isEqualTo(Rank.FIFTH);
        assertThat(Rank.of(3, false).getPrize()).isEqualTo(5_000L);
    }

    @Test
    @DisplayName("그 외의 조합은 NONE(0원)")
    void nonePrize() {
        assertThat(Rank.of(2, false)).isEqualTo(Rank.NONE);
        assertThat(Rank.of(0, false)).isEqualTo(Rank.NONE);
        assertThat(Rank.of(1, true)).isEqualTo(Rank.NONE);
        assertThat(Rank.of(2, true)).isEqualTo(Rank.NONE);
        assertThat(Rank.NONE.getPrize()).isEqualTo(0L);
        assertThat(Rank.NONE.getMatchCount()).isEqualTo(0);
    }
}
