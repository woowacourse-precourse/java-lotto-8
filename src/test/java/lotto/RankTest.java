package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import lotto.domain.Rank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RankTest {

    @Test
    @DisplayName("6개 일치하면 1등을 반환한다")
    void findFirstRank() {
        Rank rank = Rank.findRank(6, false);
        assertThat(rank).isEqualTo(Rank.FIRST);
        assertThat(rank.getPrize()).isEqualTo(2_000_000_000L);
    }

    @Test
    @DisplayName("5개 일치 + 보너스 일치하면 2등을 반환한다")
    void findSecondRank() {
        Rank rank = Rank.findRank(5, true);
        assertThat(rank).isEqualTo(Rank.SECOND);
        assertThat(rank.getPrize()).isEqualTo(30_000_000L);
    }

    @Test
    @DisplayName("5개 일치 + 보너스 불일치면 3등을 반환한다")
    void findThirdRank() {
        Rank rank = Rank.findRank(5, false);
        assertThat(rank).isEqualTo(Rank.THIRD);
        assertThat(rank.getPrize()).isEqualTo(1_500_000L);
    }

    @Test
    @DisplayName("4개 일치면 4등을 반환한다")
    void findFourthRank() {
        Rank rank = Rank.findRank(4, false);
        assertThat(rank).isEqualTo(Rank.FOURTH);
        assertThat(rank.getPrize()).isEqualTo(50_000L);
    }

    @Test
    @DisplayName("3개 일치면 5등을 반환한다")
    void findFifthRank() {
        Rank rank = Rank.findRank(3, false);
        assertThat(rank).isEqualTo(Rank.FIFTH);
        assertThat(rank.getPrize()).isEqualTo(5_000L);
    }

    @Test
    @DisplayName("2개 이하 일치면 낙첨(NONE)을 반환한다")
    void findNoneRank() {
        assertThat(Rank.findRank(2, false)).isEqualTo(Rank.NONE);
        assertThat(Rank.findRank(0, false)).isEqualTo(Rank.NONE);
        assertThat(Rank.findRank(1, true)).isEqualTo(Rank.NONE);
    }

    @Test
    @DisplayName("각 Rank는 올바른 상금을 가진다")
    void rankPrizeValues() {
        assertThat(Rank.FIRST.getPrize()).isEqualTo(2_000_000_000L);
        assertThat(Rank.SECOND.getPrize()).isEqualTo(30_000_000L);
        assertThat(Rank.THIRD.getPrize()).isEqualTo(1_500_000L);
        assertThat(Rank.FOURTH.getPrize()).isEqualTo(50_000L);
        assertThat(Rank.FIFTH.getPrize()).isEqualTo(5_000L);
        assertThat(Rank.NONE.getPrize()).isZero();
    }
}
