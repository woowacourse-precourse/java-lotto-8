package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {

    @DisplayName("6개 일치하면 1등이다")
    @Test
    void firstRank() {
        Rank rank = Rank.valueOf(6, false);

        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @DisplayName("5개 일치하고 보너스가 일치하면 2등이다")
    @Test
    void secondRank() {
        Rank rank = Rank.valueOf(5, true);

        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @DisplayName("5개 일치하고 보너스가 불일치하면 3등이다")
    @Test
    void thirdRank() {
        Rank rank = Rank.valueOf(5, false);

        assertThat(rank).isEqualTo(Rank.THIRD);
    }

    @DisplayName("4개 일치하면 4등이다")
    @Test
    void fourthRank() {
        Rank rank = Rank.valueOf(4, false);

        assertThat(rank).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("4개 일치하고 보너스가 일치해도 4등이다")
    @Test
    void fourthRankWithBonus() {
        Rank rank = Rank.valueOf(4, true);

        assertThat(rank).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("3개 일치하면 5등이다")
    @Test
    void fifthRank() {
        Rank rank = Rank.valueOf(3, false);

        assertThat(rank).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("3개 일치하고 보너스가 일치해도 5등이다")
    @Test
    void fifthRankWithBonus() {
        Rank rank = Rank.valueOf(3, true);

        assertThat(rank).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("2개 이하 일치하면 낙첨이다")
    @Test
    void noneRankWithTwoMatches() {
        Rank rank = Rank.valueOf(2, false);

        assertThat(rank).isEqualTo(Rank.NONE);
    }

    @DisplayName("1개 일치하면 낙첨이다")
    @Test
    void noneRankWithOneMatch() {
        Rank rank = Rank.valueOf(1, false);

        assertThat(rank).isEqualTo(Rank.NONE);
    }

    @DisplayName("0개 일치하면 낙첨이다")
    @Test
    void noneRankWithNoMatch() {
        Rank rank = Rank.valueOf(0, false);

        assertThat(rank).isEqualTo(Rank.NONE);
    }

    @DisplayName("1등 상금은 2,000,000,000원이다")
    @Test
    void firstRankPrize() {
        assertThat(Rank.FIRST.getPrize()).isEqualTo(2_000_000_000);
    }

    @DisplayName("2등 상금은 30,000,000원이다")
    @Test
    void secondRankPrize() {
        assertThat(Rank.SECOND.getPrize()).isEqualTo(30_000_000);
    }

    @DisplayName("3등 상금은 1,500,000원이다")
    @Test
    void thirdRankPrize() {
        assertThat(Rank.THIRD.getPrize()).isEqualTo(1_500_000);
    }

    @DisplayName("4등 상금은 50,000원이다")
    @Test
    void fourthRankPrize() {
        assertThat(Rank.FOURTH.getPrize()).isEqualTo(50_000);
    }

    @DisplayName("5등 상금은 5,000원이다")
    @Test
    void fifthRankPrize() {
        assertThat(Rank.FIFTH.getPrize()).isEqualTo(5_000);
    }

    @DisplayName("낙첨 상금은 0원이다")
    @Test
    void noneRankPrize() {
        assertThat(Rank.NONE.getPrize()).isEqualTo(0);
    }

    @DisplayName("1등은 당첨이다")
    @Test
    void firstRankIsWinning() {
        assertThat(Rank.FIRST.isWinning()).isTrue();
    }

    @DisplayName("2등은 당첨이다")
    @Test
    void secondRankIsWinning() {
        assertThat(Rank.SECOND.isWinning()).isTrue();
    }

    @DisplayName("3등은 당첨이다")
    @Test
    void thirdRankIsWinning() {
        assertThat(Rank.THIRD.isWinning()).isTrue();
    }

    @DisplayName("4등은 당첨이다")
    @Test
    void fourthRankIsWinning() {
        assertThat(Rank.FOURTH.isWinning()).isTrue();
    }

    @DisplayName("5등은 당첨이다")
    @Test
    void fifthRankIsWinning() {
        assertThat(Rank.FIFTH.isWinning()).isTrue();
    }

    @DisplayName("낙첨은 당첨이 아니다")
    @Test
    void noneRankIsNotWinning() {
        assertThat(Rank.NONE.isWinning()).isFalse();
    }

    @DisplayName("2등은 보너스가 필요하다")
    @Test
    void secondRankRequireBonus() {
        assertThat(Rank.SECOND.isRequireBonus()).isTrue();
    }

    @DisplayName("1등은 보너스가 필요없다")
    @Test
    void firstRankNotRequireBonus() {
        assertThat(Rank.FIRST.isRequireBonus()).isFalse();
    }

    @DisplayName("3등은 보너스가 필요없다")
    @Test
    void thirdRankNotRequireBonus() {
        assertThat(Rank.THIRD.isRequireBonus()).isFalse();
    }
}
