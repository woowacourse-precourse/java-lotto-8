package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Rank Enum 단위 테스트")

public class RankTest {
    @Nested
    @DisplayName("valueOf 메서드는")
    class ValueOf {

        @Test
        @DisplayName("6개 일치 시 Rank.FIRST를 반환한다.")
        void valueOf_6_Matches() {
            assertThat(Rank.valueOf(6, false)).isEqualTo(Rank.FIRST);
            assertThat(Rank.valueOf(6, true)).isEqualTo(Rank.FIRST);
        }

        @Test
        @DisplayName("5개 일치 + 보너스 일치 시 Rank.SECOND를 반환한다.")
        void valueOf_5_Matches_With_Bonus() {
            assertThat(Rank.valueOf(5, true)).isEqualTo(Rank.SECOND);
        }

        @Test
        @DisplayName("5개 일치 + 보너스 불일치 시 Rank.THIRD를 반환한다.")
        void valueOf_5_Matches_Without_Bonus() {
            assertThat(Rank.valueOf(5, false)).isEqualTo(Rank.THIRD);
        }

        @Test
        @DisplayName("4개 일치 시 Rank.FOURTH를 반환한다.")
        void valueOf_4_Matches() {
            assertThat(Rank.valueOf(4, false)).isEqualTo(Rank.FOURTH);
            assertThat(Rank.valueOf(4, true)).isEqualTo(Rank.FOURTH);
        }

        @Test
        @DisplayName("3개 일치 시 Rank.FIFTH를 반환한다.")
        void valueOf_3_Matches() {
            assertThat(Rank.valueOf(3, false)).isEqualTo(Rank.FIFTH);
            assertThat(Rank.valueOf(3, true)).isEqualTo(Rank.FIFTH);
        }

        @ParameterizedTest(name = "{0}개 일치 시")
        @DisplayName("2개 이하 일치 시 Rank.MISS를 반환한다.")
        @CsvSource({"2, true", "2, false", "1, true", "1, false", "0, true", "0, false"})
        void valueOf_2_Or_Less_Matches(int matchCount, boolean bonusMatch) {
            assertThat(Rank.valueOf(matchCount, bonusMatch)).isEqualTo(Rank.MISS);
        }
    }

    @Nested
    @DisplayName("각 Rank 상수는")
    class RankConstants {

        @Test
        @DisplayName("정확한 일치 개수(matchCount)를 가져야 한다.")
        void getMatchCount_Correctly() {
            assertThat(Rank.FIRST.getMatchCount()).isEqualTo(6);
            assertThat(Rank.SECOND.getMatchCount()).isEqualTo(5);
            assertThat(Rank.THIRD.getMatchCount()).isEqualTo(5);
            assertThat(Rank.FOURTH.getMatchCount()).isEqualTo(4);
            assertThat(Rank.FIFTH.getMatchCount()).isEqualTo(3);
            assertThat(Rank.MISS.getMatchCount()).isEqualTo(0);
        }

        @Test
        @DisplayName("정확한 당첨금(prizeMoney)을 가져야 한다.")
        void getPrizeMoney_Correctly() {
            assertThat(Rank.FIRST.getPrizeMoney()).isEqualTo(2_000_000_000L);
            assertThat(Rank.SECOND.getPrizeMoney()).isEqualTo(30_000_000L);
            assertThat(Rank.THIRD.getPrizeMoney()).isEqualTo(1_500_000L);
            assertThat(Rank.FOURTH.getPrizeMoney()).isEqualTo(50_000L);
            assertThat(Rank.FIFTH.getPrizeMoney()).isEqualTo(5_000L);
            assertThat(Rank.MISS.getPrizeMoney()).isEqualTo(0L);
        }
    }
}
