package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {

    @Test
    @DisplayName("6 matches equals FIRST rank")
    void first_rank() {
        Rank rank = Rank.of(6, false);

        assertThat(rank).isEqualTo(Rank.FIRST);
        assertThat(rank.getPrize()).isEqualTo(2_000_000_000);
    }

    @Test
    @DisplayName("5 matches + bonus equals SECOND rank")
    void second_rank() {
        Rank rank = Rank.of(5, true);

        assertThat(rank).isEqualTo(Rank.SECOND);
        assertThat(rank.getPrize()).isEqualTo(30_000_000);
    }

    @Test
    @DisplayName("5 matches equals THIRD rank")
    void third_rank() {
        Rank rank = Rank.of(5, false);

        assertThat(rank).isEqualTo(Rank.THIRD);
        assertThat(rank.getPrize()).isEqualTo(1_500_000);
    }

    @Test
    @DisplayName("4 matches equals FOURTH rank")
    void fourth_rank() {
        Rank rank = Rank.of(4, false);

        assertThat(rank).isEqualTo(Rank.FOURTH);
        assertThat(rank.getPrize()).isEqualTo(50_000);
    }

    @Test
    @DisplayName("3 matches equals FIFTH rank")
    void fifth_rank() {
        Rank rank = Rank.of(3, false);

        assertThat(rank).isEqualTo(Rank.FIFTH);
        assertThat(rank.getPrize()).isEqualTo(5_000);
    }

    @ParameterizedTest
    @CsvSource({
            "0, false",
            "1, false",
            "2, false",
            "2, true"
    })
    @DisplayName("2 or less matches equals no rank")
    void no_rank(int matchCount, boolean matchBonus) {
        Rank rank = Rank.of(matchCount, matchBonus);

        assertThat(rank).isEqualTo(Rank.NONE);
        assertThat(rank.isWinning()).isFalse();
    }

    @Test
    @DisplayName("Winning ranks have prizes")
    void winning_rank_has_prize() {
        assertThat(Rank.FIRST.isWinning()).isTrue();
        assertThat(Rank.SECOND.isWinning()).isTrue();
        assertThat(Rank.THIRD.isWinning()).isTrue();
        assertThat(Rank.FOURTH.isWinning()).isTrue();
        assertThat(Rank.FIFTH.isWinning()).isTrue();
    }
}
