package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class RankTest {
    @ParameterizedTest
    @CsvSource({
            "6, false, FIRST",
            "5, true, SECOND",
            "5, false, THIRD"
    })
    void 일치_개수와_보너스_매치_여부로_등수를_반환(int matchCount, boolean matchBonus, Rank expectedRank) {
        Rank result = Rank.valueOf(matchCount, matchBonus);

        assertThat(result).isEqualTo(expectedRank);
    }
}
