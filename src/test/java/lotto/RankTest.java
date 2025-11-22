package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {

    @DisplayName("일치 개수와 보너스 일치 여부에 따라 정확한 Rank를 반환한다.")
    @ParameterizedTest
    @CsvSource(value = {"6, false, FIRST", "5, true, SECOND", "5, false, THIRD", "4, false, FOURTH", "3, false, FIFTH", "2, false, NONE"})
    void checkRankOf(int matchCount, boolean bonusMatch, Rank expectedRank) {
        assertThat(Rank.of(matchCount, bonusMatch)).isEqualTo(expectedRank);
    }
}