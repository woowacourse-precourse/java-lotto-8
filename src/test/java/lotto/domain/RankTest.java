package lotto.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class RankTest {

    @Test
    void 일등_테스트() {
        // when
        Rank rank = Rank.valueOf(6, false);

        // then
        assertThat(rank).isEqualTo(Rank.FIRST);
        assertThat(rank.getPrize()).isEqualTo(2_000_000_000);
    }

    @Test
    void 이등_테스트() {
        // when
        Rank rank = Rank.valueOf(5, true);

        // then
        assertThat(rank).isEqualTo(Rank.SECOND);
        assertThat(rank.getPrize()).isEqualTo(30_000_000);
    }

    @Test
    void 삼등_테스트() {
        // when
        Rank rank = Rank.valueOf(5, false);

        // then
        assertThat(rank).isEqualTo(Rank.THIRD);
        assertThat(rank.getPrize()).isEqualTo(1_500_000);
    }

    @Test
    void 꽝_테스트() {
        // when
        Rank rank = Rank.valueOf(0, false);

        // then
        assertThat(rank).isEqualTo(Rank.MISS);
        assertThat(rank.getPrize()).isEqualTo(0);
    }
}