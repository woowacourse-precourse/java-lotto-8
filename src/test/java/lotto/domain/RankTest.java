package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {

    @DisplayName("6개 번호가 일치하면 1등")
    @Test
    void 일치_6개는_1등() {
        Rank rank = Rank.determineRank(6, false);
        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @DisplayName("5개 번호 일치하고 보너스 번호가 일치하면 2등")
    @Test
    void 일치_5개_보너스_일치는_2등() {
        Rank rank = Rank.determineRank(5, true);
        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @DisplayName("5개 번호 일치하고 보너스 번호가 없으면 3등")
    @Test
    void 일치_5개_보너스_미일치는_3등() {
        Rank rank = Rank.determineRank(5, false);
        assertThat(rank).isEqualTo(Rank.THIRD);
    }

    @DisplayName("4개 번호가 일치하면 4등")
    @Test
    void 일치_4개는_4등() {
        Rank rank = Rank.determineRank(4, false);
        assertThat(rank).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("3개 번호가 일치하면 5등")
    @Test
    void 일치_3개는_5등() {
        Rank rank = Rank.determineRank(3, false);
        assertThat(rank).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("2개 이하 번호가 일치하면 낙첨")
    @Test
    void 일치_2개_이하는_낙첨() {
        Rank rank2 = Rank.determineRank(2, false);
        Rank rank1 = Rank.determineRank(1, false);
        Rank rank0 = Rank.determineRank(0, false);

        assertThat(rank2).isEqualTo(Rank.NONE);
        assertThat(rank1).isEqualTo(Rank.NONE);
        assertThat(rank0).isEqualTo(Rank.NONE);
    }

    @DisplayName("각 등급별 당첨 금액이 올바르다")
    @Test
    void 각_등급별_당첨_금액_검증() {
        assertThat(Rank.FIRST.getPrize()).isEqualTo(2_000_000_000L);
        assertThat(Rank.SECOND.getPrize()).isEqualTo(30_000_000L);
        assertThat(Rank.THIRD.getPrize()).isEqualTo(1_500_000L);
        assertThat(Rank.FOURTH.getPrize()).isEqualTo(50_000L);
        assertThat(Rank.FIFTH.getPrize()).isEqualTo(5_000L);
        assertThat(Rank.NONE.getPrize()).isEqualTo(0L);
    }
}

