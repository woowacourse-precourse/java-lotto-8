package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayName("LottoResult 클래스")
class LottoResultTest {

    @Nested
    @DisplayName("당첨 통계 계산")
    class RankStatisticsTest {
        private Amount amount;

        @BeforeEach
        void setUp() {
            amount = new Amount(10000);
        }

        @Test
        @DisplayName("1등 1개, 3등 2개, 꽝 3개가 포함된 리스트로 생성 시 올바른 통계 결과를 반환한다.")
        void givenMixedRanks() {
            // given
            List<LottoRank> ranks = List.of(
                    LottoRank.FIRST,
                    LottoRank.THIRD,
                    LottoRank.THIRD,
                    LottoRank.LOSE,
                    LottoRank.LOSE,
                    LottoRank.LOSE
            );

            // when
            LottoResult result = new LottoResult(ranks, amount);
            Map<LottoRank, Integer> rankCounts = result.getRankCounts();

            // then
            assertThat(rankCounts)
                    .containsEntry(LottoRank.FIRST, 1)
                    .containsEntry(LottoRank.SECOND, 0)
                    .containsEntry(LottoRank.THIRD, 2)
                    .containsEntry(LottoRank.FOURTH, 0)
                    .containsEntry(LottoRank.FIFTH, 0);
        }

        @Test
        @DisplayName("꽝만 포함된 리스트로 생성 시, 1~5등의 통계가 모두 0이다.")
        void givenAllLoseRanks() {
            // given
            List<LottoRank> ranks = List.of(
                    LottoRank.LOSE,
                    LottoRank.LOSE,
                    LottoRank.LOSE
            );

            // when
            LottoResult result = new LottoResult(ranks, amount);
            Map<LottoRank, Integer> rankCounts = result.getRankCounts();

            // then
            assertThat(rankCounts.values()).allMatch(count -> count == 0);
        }

        @Test
        @DisplayName("통계결과에는 꽝이 포함되지 않는다.")
        void givenRanksIncludeLose() {
            // given
            List<LottoRank> ranks = List.of(LottoRank.LOSE, LottoRank.FIFTH);

            // when
            LottoResult result = new LottoResult(ranks, amount);
            Map<LottoRank, Integer> rankCounts = result.getRankCounts();

            // then
            assertThat(rankCounts)
                    .containsKey(LottoRank.FIFTH)
                    .doesNotContainKey(LottoRank.LOSE);
        }
    }

    @Nested
    @DisplayName("수익률 계산")
    class ProfitRateTest {

        @Test
        @DisplayName("로또 8천원어치를 구매하고 5등 당첨 시, 수익률 0.625를 반환한다.")
        void givenLoss_whenCalculatingProfit() {
            // given
            Amount amount = new Amount(8000);
            List<LottoRank> ranks = List.of(LottoRank.FIFTH);

            // when
            LottoResult result = new LottoResult(ranks, amount);
            double profitRate = result.getProfitRate();

            // then
            assertThat(profitRate).isEqualTo(0.625);
        }

        @Test
        @DisplayName("로또 천원어치를 구매하고 4등 당첨 시, 수익률 50.0을 반환한다")
        void givenProfit_whenCalculatingProfit() {
            // given
            Amount amount = new Amount(1000);
            List<LottoRank> ranks = List.of(LottoRank.FOURTH);

            // when
            LottoResult result = new LottoResult(ranks, amount);
            double profitRate = result.getProfitRate();

            // then
            assertThat(profitRate).isEqualTo(50.0);
        }

        @Test
        @DisplayName("로또 3천원어치를 구매하고 당첨금이 0원일 시, 수익률 0.0을 반환한다")
        void givenNoPrize() {
            // given
            Amount amount = new Amount(3000);
            List<LottoRank> ranks = List.of(LottoRank.LOSE, LottoRank.LOSE, LottoRank.LOSE); // 0원 당첨

            // when
            LottoResult result = new LottoResult(ranks, amount);
            double profitRate = result.getProfitRate();

            // then
            assertThat(profitRate).isEqualTo(0.0);
        }
    }
}
