package lotto.domain.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class RankTest {

    @Nested
    @DisplayName("등수 매핑 from(match, bonus)")
    class Mapping {

        @Test
        @DisplayName("6개 일치 → 1등")
        void firstPrize() {
            assertThat(Rank.from(6, false)).isEqualTo(Rank.FIRST);
            // 보너스 여부는 6개 일치에서는 무의미(동일 결과)여도 무방
            assertThat(Rank.from(6, true)).isEqualTo(Rank.FIRST);
        }

        @Test
        @DisplayName("5개+보너스 일치 → 2등 / 5개만 일치 → 3등")
        void secondThirdPrize() {
            assertThat(Rank.from(5, true)).isEqualTo(Rank.SECOND);
            assertThat(Rank.from(5, false)).isEqualTo(Rank.THIRD);
        }

        @ParameterizedTest(name = "[{index}] {0}개 일치 → {1}")
        @CsvSource({
                "4, FOURTH",
                "3, FIFTH"
        })
        @DisplayName("4개/3개 일치 매핑")
        void fourthFifth(int match, Rank expected) {
            assertThat(Rank.from(match, false)).isEqualTo(expected);
            // 4개/3개 일치에서는 보너스 여부 무관
            assertThat(Rank.from(match, true)).isEqualTo(expected);
        }

        @ParameterizedTest(name = "[{index}] 낙첨 케이스: match={0}, bonus={1}")
        @CsvSource({
                "0, false",
                "1, false",
                "2, false",
                "0, true",
                "1, true",
                "2, true"
        })
        @DisplayName("그 외는 낙첨(MISS)")
        void miss(int match, boolean bonus) {
            assertThat(Rank.from(match, bonus)).isEqualTo(Rank.MISS);
        }
    }

    @Nested
    @DisplayName("상금 테이블")
    class PrizeTable {

        @Test
        @DisplayName("각 등수의 상금이 요구사항과 일치한다 (long)")
        void prizeAmounts() {
            assertThat(Rank.FIRST.prize()).isEqualTo(2_000_000_000L);
            assertThat(Rank.SECOND.prize()).isEqualTo(30_000_000L);
            assertThat(Rank.THIRD.prize()).isEqualTo(1_500_000L);
            assertThat(Rank.FOURTH.prize()).isEqualTo(50_000L);
            assertThat(Rank.FIFTH.prize()).isEqualTo(5_000L);
            assertThat(Rank.MISS.prize()).isEqualTo(0L);
        }

        @Test
        @DisplayName("당첨 등수 여부 플래그")
        void winningFlag() {
            assertThat(Rank.FIRST.isWinning()).isTrue();
            assertThat(Rank.SECOND.isWinning()).isTrue();
            assertThat(Rank.THIRD.isWinning()).isTrue();
            assertThat(Rank.FOURTH.isWinning()).isTrue();
            assertThat(Rank.FIFTH.isWinning()).isTrue();
            assertThat(Rank.MISS.isWinning()).isFalse();
        }
    }
}
