package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RankTest {

    @Test
    @DisplayName("매칭 결과에 따라 올바른 Rank를 반환해야 한다")
    void shouldReturnCorrectRank_givenMatchResult() {
        // given
        WinningLotto.MatchResult firstMatch = new WinningLotto.MatchResult(6, false);
        WinningLotto.MatchResult secondMatch = new WinningLotto.MatchResult(5, true);
        WinningLotto.MatchResult thirdMatch = new WinningLotto.MatchResult(5, false);
        WinningLotto.MatchResult fourthMatch = new WinningLotto.MatchResult(4, false);
        WinningLotto.MatchResult fifthMatch = new WinningLotto.MatchResult(3, false);
        WinningLotto.MatchResult noneMatch = new WinningLotto.MatchResult(2, false);

        // when & then
        assertThat(Rank.valueOf(firstMatch)).isEqualTo(Rank.FIRST);
        assertThat(Rank.valueOf(secondMatch)).isEqualTo(Rank.SECOND);
        assertThat(Rank.valueOf(thirdMatch)).isEqualTo(Rank.THIRD);
        assertThat(Rank.valueOf(fourthMatch)).isEqualTo(Rank.FOURTH);
        assertThat(Rank.valueOf(fifthMatch)).isEqualTo(Rank.FIFTH);
        assertThat(Rank.valueOf(noneMatch)).isEqualTo(Rank.NONE);
    }

    @Test
    @DisplayName("당첨 개수에 맞게 총 상금을 반환해야 한다")
    void shouldCalculateTotalPrize_givenCount() {
        // given
        Rank rank = Rank.FIRST;
        int count = 10;

        // when
        long totalPrize = rank.calculatePrize(count);

        // then
        assertThat(totalPrize).isEqualTo((long) rank.prize() * count);
    }
}
