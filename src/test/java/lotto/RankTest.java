package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {
    @Test
    @DisplayName("6개 일치하면 1등")
    void rank_first() {
        Rank rank = Rank.valueOf(6, false);
        assertThat(rank).isEqualTo(Rank.FIRST);
        assertThat(rank.getPrize()).isEqualTo(2_000_000_000);
    }

    @Test
    @DisplayName("5개 일치하고 보너스 일치하면 2등")
    void rank_second() {
        Rank rank = Rank.valueOf(5, true);
        assertThat(rank).isEqualTo(Rank.SECOND);
        assertThat(rank.getPrize()).isEqualTo(30_000_000);
    }

    @Test
    @DisplayName("5개 일치하고 보너스 불일치하면 3등")
    void rank_third() {
        Rank rank = Rank.valueOf(5, false);
        assertThat(rank).isEqualTo(Rank.THIRD);
        assertThat(rank.getPrize()).isEqualTo(1_500_000);
    }

    @Test
    @DisplayName("4개 일치하면 4등")
    void rank_fourth() {
        Rank rank = Rank.valueOf(4, false);
        assertThat(rank).isEqualTo(Rank.FOURTH);
        assertThat(rank.getPrize()).isEqualTo(50_000);
    }

    @Test
    @DisplayName("3개 일치하면 5등")
    void rank_fifth() {
        Rank rank = Rank.valueOf(3, false);
        assertThat(rank).isEqualTo(Rank.FIFTH);
        assertThat(rank.getPrize()).isEqualTo(5_000);
    }

    @Test
    @DisplayName("2개 이하 일치하면 당첨되지 않음")
    void rank_none() {
        Rank rank1 = Rank.valueOf(2, false);
        Rank rank2 = Rank.valueOf(1, false);
        Rank rank3 = Rank.valueOf(0, false);
        
        assertThat(rank1).isEqualTo(Rank.NONE);
        assertThat(rank2).isEqualTo(Rank.NONE);
        assertThat(rank3).isEqualTo(Rank.NONE);
        assertThat(rank1.getPrize()).isEqualTo(0);
    }
}

