package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class RankTest {

    @DisplayName("일치 개수와 보너스 여부에 따라 정확한 Rank를 반환한다.")
    @ParameterizedTest
    @CsvSource({
            "6, false, FIRST",
            "5, true, SECOND",
            "5, false, THIRD",
            "4, false, FOURTH",
            "3, false, FIFTH",
            "2, true, MISS",
            "1, false, MISS",
            "0, true, MISS"
    })
    void valueOfRank(int matchCount, boolean hasBonus, Rank expectedRank) {
        assertThat(Rank.valueOf(matchCount, hasBonus)).isEqualTo(expectedRank);
    }
}