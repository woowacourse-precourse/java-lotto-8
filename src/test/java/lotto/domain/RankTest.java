package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class RankTest {

    @ParameterizedTest
    @CsvSource(value = {
            "6, false, FIRST",  // 6개 일치
            "5, true, SECOND",  // 5개 + 보너스 일치
            "5, false, THIRD",  // 5개 일치
            "4, false, FOURTH", // 4개 일치
            "4, true, FOURTH",  // 4개 일치 (보너스 무관)
            "3, false, FIFTH",  // 3개 일치
            "3, true, FIFTH",   // 3개 일치 (보너스 무관)
            "2, false, MISS",   // 2개 일치
            "1, true, MISS",    // 1개 일치
            "0, false, MISS"    // 0개 일치
    })
    @DisplayName("일치 개수와 보너스 여부에 따라 정확한 등수를 반환한다")
    void valueOf_ShouldReturnCorrectRank(long matchCount, boolean matchBonus, Rank expectedRank) {
        // when
        Rank result = Rank.valueOf(matchCount, matchBonus);

        // then
        assertThat(result).isEqualTo(expectedRank);
    }

    @ParameterizedTest
    @CsvSource({
            "FIRST, 2000000000",
            "SECOND, 30000000",
            "THIRD, 1500000",
            "FOURTH, 50000",
            "FIFTH, 5000",
            "MISS, 0"
    })
    @DisplayName("각 등수는 정확한 상금을 가진다")
    void getPrizeMoney_ShouldReturnCorrectAmount(Rank rank, long expectedPrize) {
        // when & then
        assertThat(rank.getPrizeMoney()).isEqualTo(expectedPrize);
    }
}
