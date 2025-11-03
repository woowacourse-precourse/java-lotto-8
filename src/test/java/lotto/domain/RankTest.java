package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {

    @DisplayName("일치하는 개수가 6개면 1등이다")
    @Test
    void firstRankWhenSixMatches() {
        Rank rank = Rank.of(6, false);

        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @DisplayName("일치하는 개수가 5개고 보너스 숫자가 일치하면 2등이다")
    @Test
    void secondRankWhenFiveMatchesWithBonus() {
        Rank rank = Rank.of(5, true);

        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @DisplayName("일치하는 개수가 5개고 보너스 숫자는 불일치하면 3등이다")
    @Test
    void thirdRankWhenFiveMatchesWithoutBonus() {
        Rank rank = Rank.of(5, false);

        assertThat(rank).isEqualTo(Rank.THIRD);
    }

    @DisplayName("일치하는 개수가 4개면 4등이다")
    @Test
    void fourthRankWhenFourMatches() {
        Rank rank = Rank.of(4, false);

        assertThat(rank).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("일치하는 개수가 3개면 5등이다")
    @Test
    void fifthRankWhenThreeMatches() {
        Rank rank = Rank.of(3, false);

        assertThat(rank).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("일치하는 숫자가 2개 이하면 꽝이다")
    @Test
    void noneRankWhenLessThanThreeMatches() {
        Rank rank1 = Rank.of(2, false);
        Rank rank2 = Rank.of(1, false);
        Rank rank3 = Rank.of(0, false);

        assertThat(rank1).isEqualTo(Rank.NONE);
        assertThat(rank2).isEqualTo(Rank.NONE);
        assertThat(rank3).isEqualTo(Rank.NONE);
    }

    @DisplayName("당첨 금액을 반환한다")
    @Test
    void getPrize() {
        Rank firstRank = Rank.of(6, false);

        int prize = firstRank.getPrize();

        assertThat(prize).isEqualTo(2_000_000_000);
    }
}