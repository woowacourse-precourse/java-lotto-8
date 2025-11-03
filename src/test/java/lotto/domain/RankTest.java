package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {
    @Test
    @DisplayName("6개 일치하면 1등이다")
    void 일치하는_번호_6개면_1등이다() {
        Rank rank = Rank.valueOf(6, false);
        assertThat(rank).isEqualTo(Rank.FIRST);
        assertThat(rank.getPrize()).isEqualTo(2_000_000_000);
    }

    @Test
    @DisplayName("5개 일치하고 보너스 번호 일치하면 2등이다")
    void 일치하는_번호_5개_보너스_일치면_2등이다() {
        Rank rank = Rank.valueOf(5, true);
        assertThat(rank).isEqualTo(Rank.SECOND);
        assertThat(rank.getPrize()).isEqualTo(30_000_000);
    }

    @Test
    @DisplayName("5개 일치하면 3등이다")
    void 일치하는_번호_5개면_3등이다() {
        Rank rank = Rank.valueOf(5, false);
        assertThat(rank).isEqualTo(Rank.THIRD);
        assertThat(rank.getPrize()).isEqualTo(1_500_000);
    }

    @Test
    @DisplayName("4개 일치하면 4등이다")
    void 일치하는_번호_4개면_4등이다() {
        Rank rank = Rank.valueOf(4, false);
        assertThat(rank).isEqualTo(Rank.FOURTH);
        assertThat(rank.getPrize()).isEqualTo(50_000);
    }

    @Test
    @DisplayName("3개 일치하면 5등이다")
    void 일치하는_번호_3개면_5등이다() {
        Rank rank = Rank.valueOf(3, false);
        assertThat(rank).isEqualTo(Rank.FIFTH);
        assertThat(rank.getPrize()).isEqualTo(5_000);
    }

    @Test
    @DisplayName("3개 미만이면 낙첨이다")
    void 일치하는_번호_3개_미만이면_낙첨이다() {
        Rank rank = Rank.valueOf(2, false);
        assertThat(rank).isEqualTo(Rank.MISS);
        assertThat(rank.getPrize()).isEqualTo(0);
    }
}

