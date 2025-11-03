package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class RankTest {

    @DisplayName("일치 개수와 보너스로 등수를 판정한다")
    @ParameterizedTest
    @CsvSource({
            "6, false, FIRST",
            "6, true, FIRST",
            "5, true, SECOND",
            "5, false, THIRD",
            "4, false, FOURTH",
            "4, true, FOURTH",
            "3, false, FIFTH",
            "3, true, FIFTH",
            "2, false, NONE",
            "1, false, NONE",
            "0, false, NONE"
    })
    void 등수_판정(int matchCount, boolean hasBonus, String expectedRankName) {
        Rank rank = Rank.of(matchCount, hasBonus);

        assertThat(rank.name()).isEqualTo(expectedRankName);
    }

    @DisplayName("당첨 순위는 5등부터 1등 순서다")
    @Test
    void 당첨_순위_순서() {
        assertThat(Rank.getWinningRanks()).containsExactly(
                Rank.FIFTH,
                Rank.FOURTH,
                Rank.THIRD,
                Rank.SECOND,
                Rank.FIRST
        );
    }
}