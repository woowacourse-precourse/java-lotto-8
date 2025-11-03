package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {

    @DisplayName("일치 개수와 보너스 여부로 올바른 등수를 반환한다.")
    @ParameterizedTest
    @CsvSource({
            "6, false, FIRST",   // 1등 (보너스 무관)
            "5, true, SECOND",  // 2등
            "5, false, THIRD",   // 3등
            "4, false, FOURTH",  // 4등 (보너스 무관)
            "3, false, FIFTH",   // 5등 (보너스 무관)
            "2, false, MISS",    // 낙첨 (보너스 무관)
            "1, true, MISS",     // 낙첨 (보너스 무관)
            "0, true, MISS"      // 낙첨 (보너스 무관)
    })
    void valueOfTest(int matchCount, boolean hasBonus, Rank expectedRank) {
        assertThat(Rank.valueOf(matchCount, hasBonus)).isEqualTo(expectedRank);
    }

    @DisplayName("각 등수의 상금이 올바르게 반환된다.")
    @Test
    void getPrizeMoneyTest() {
        assertThat(Rank.FIRST.getPrizeMoney()).isEqualTo(2_000_000_000L);
        assertThat(Rank.SECOND.getPrizeMoney()).isEqualTo(30_000_000L);
        assertThat(Rank.THIRD.getPrizeMoney()).isEqualTo(1_500_000L);
        assertThat(Rank.FOURTH.getPrizeMoney()).isEqualTo(50_000L);
        assertThat(Rank.FIFTH.getPrizeMoney()).isEqualTo(5_000L);
        assertThat(Rank.MISS.getPrizeMoney()).isEqualTo(0L);
    }
}