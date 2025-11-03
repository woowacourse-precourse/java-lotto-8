package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {

    @DisplayName("일치 개수와 보너스 볼 여부에 따라 정확한 등수를 반환한다.")
    @ParameterizedTest
    @CsvSource({
            "6, false, FIRST",
            "5, true, SECOND",
            "5, false, THIRD",
            "4, true, FOURTH",
            "4, false, FOURTH",
            "3, true, FIFTH",
            "3, false, FIFTH",
            "2, true, MISS",
            "1, false, MISS",
            "0, false, MISS"
    })
    void 일치_개수와_보너스로_등수_결정_테스트(int matchCount, boolean bonusMatch, Rank expectedRank) {
        // when
        Rank result = Rank.valueOf(matchCount, bonusMatch);

        // then
        assertThat(result).isEqualTo(expectedRank);
    }
}