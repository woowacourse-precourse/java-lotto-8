package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoStatisticsTest {

    @Test
    @DisplayName("등수별 당첨 개수를 집계한다")
    void countRanks() {
        List<Rank> ranks = List.of(
                Rank.FIFTH, Rank.FIFTH, Rank.FOURTH,
                Rank.NONE, Rank.NONE
        );
        LottoStatistics statistics = new LottoStatistics(ranks, 5000);

        assertThat(statistics.getCountByRank(Rank.FIFTH)).isEqualTo(2);
        assertThat(statistics.getCountByRank(Rank.FOURTH)).isEqualTo(1);
        assertThat(statistics.getCountByRank(Rank.NONE)).isEqualTo(2);
    }

    @Test
    @DisplayName("당첨되지 않은 등수는 0개로 반환한다")
    void getCountByRankZero() {
        List<Rank> ranks = List.of(Rank.FIFTH, Rank.NONE);
        LottoStatistics statistics = new LottoStatistics(ranks, 2000);

        assertThat(statistics.getCountByRank(Rank.FIRST)).isEqualTo(0);
        assertThat(statistics.getCountByRank(Rank.SECOND)).isEqualTo(0);
    }

    @Test
    @DisplayName("수익률을 계산한다")
    void calculateProfitRate() {
        List<Rank> ranks = List.of(Rank.FIFTH);  // 5,000원 당첨
        LottoStatistics statistics = new LottoStatistics(ranks, 10000);

        assertThat(statistics.calculateProfitRate()).isEqualTo(50.0);
    }

    @Test
    @DisplayName("여러 등수의 상금을 합산하여 수익률을 계산한다")
    void calculateProfitRateMultipleRanks() {
        List<Rank> ranks = List.of(
                Rank.FIFTH,   // 5,000원
                Rank.FOURTH,  // 50,000원
                Rank.NONE
        );
        LottoStatistics statistics = new LottoStatistics(ranks, 10000);

        // 총 상금: 55,000원, 투자금: 10,000원 -> 550%
        assertThat(statistics.calculateProfitRate()).isEqualTo(550.0);
    }

    @Test
    @DisplayName("모두 낙첨이면 수익률은 0%다")
    void calculateProfitRateAllNone() {
        List<Rank> ranks = List.of(Rank.NONE, Rank.NONE, Rank.NONE);
        LottoStatistics statistics = new LottoStatistics(ranks, 3000);

        assertThat(statistics.calculateProfitRate()).isEqualTo(0.0);
    }

    @Test
    @DisplayName("1등 당첨 시 수익률을 계산한다")
    void calculateProfitRateFirst() {
        List<Rank> ranks = List.of(Rank.FIRST);  // 2,000,000,000원
        LottoStatistics statistics = new LottoStatistics(ranks, 1000);

        // 2,000,000,000 / 1,000 * 100 = 200,000,000%
        assertThat(statistics.calculateProfitRate()).isEqualTo(200_000_000.0);
    }
}
