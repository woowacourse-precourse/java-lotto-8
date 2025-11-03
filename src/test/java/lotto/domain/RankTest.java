package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class RankTest {

    @ParameterizedTest
    @CsvSource(value = {
            "6, TRUE, FIRST",
            "6, FALSE, FIRST",
            "5, TRUE, SECOND",
            "5, FALSE, THIRD",
            "4, TRUE, FOURTH",
            "4, FALSE, FOURTH",
            "3, FALSE, FIFTH",
            "2, FALSE, NONE",
            "1, FALSE, NONE",
            "0, FALSE, NONE",
    })
    void 조건에_일치하는_랭킹을_찾을_수_있다(int matchingCount, boolean hasBonusNumber, Rank expectedRank) {
        // when
        Rank rank = Rank.findRank(matchingCount, hasBonusNumber);
        // then
        assertThat(rank).isEqualTo(expectedRank);
    }
}
