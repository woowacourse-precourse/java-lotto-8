package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class RankTest {

    @DisplayName("일치 개수와 보너스 볼 여부에 따라 정확한 Rank를 반환한다.")
    @ParameterizedTest
    @CsvSource({
            // matchCount, bonusMatch, expectedRank
            "6, false, FIRST",
            "6, true,  FIRST",
            "5, true,  SECOND",
            "5, false, THIRD",
            "4, true,  FOURTH",
            "4, false, FOURTH",
            "3, true,  FIFTH",
            "3, false, FIFTH",
            "2, true,  MISS",
            "1, false, MISS",
            "0, true,  MISS"
    })
    void determineRank(int matchCount, boolean bonusMatch, Rank expectedRank) {
        // when
        Rank result = Rank.valueOf(matchCount, bonusMatch);

        // then
        assertThat(result).isEqualTo(expectedRank);
    }

    @DisplayName("각 Rank는 올바른 당첨금을 가진다.")
    @Test
    void checkPrizeMoney() {
        assertThat(Rank.FIRST.getPrizeMoney()).isEqualTo(2_000_000_000L);
        assertThat(Rank.SECOND.getPrizeMoney()).isEqualTo(30_000_000L);
        assertThat(Rank.THIRD.getPrizeMoney()).isEqualTo(1_500_000L);
        assertThat(Rank.FOURTH.getPrizeMoney()).isEqualTo(50_000L);
        assertThat(Rank.FIFTH.getPrizeMoney()).isEqualTo(5_000L);
        assertThat(Rank.MISS.getPrizeMoney()).isEqualTo(0L);
    }
}