package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {

    @DisplayName("일치 개수와 보너스 일치 여부에 따라 정확한 Rank를 반환한다.")
    @ParameterizedTest
    // matchCount, isBonusMatched, Expected Rank
    @CsvSource(value = {"6, false, FIRST", "5, true, SECOND", "5, false, THIRD", "4, false, FOURTH", "3, false, FIFTH"}, delimiter = ',')
    void valueOf_returnsCorrectRank(int matchCount, boolean isBonusMatched, Rank expectedRank) {
        Rank actualRank = Rank.valueOf(matchCount, isBonusMatched);
        assertThat(actualRank).isEqualTo(expectedRank);
    }

    @DisplayName("3개 미만 일치는 NONE을 반환한다.")
    @ParameterizedTest
    @CsvSource(value = {"2, false", "1, true", "0, false"})
    void valueOf_underThreeMatchesReturnsNone(int matchCount, boolean isBonusMatched) {
        Rank actualRank = Rank.valueOf(matchCount, isBonusMatched);
        assertThat(actualRank).isEqualTo(Rank.NONE);
    }
}