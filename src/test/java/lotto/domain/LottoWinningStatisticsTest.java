package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoWinningStatisticsTest {

    @DisplayName("당첨 통계를 생성한다")
    @Test
    void createStatistics() {
        Map<Rank, Integer> statisticsMap = new EnumMap<>(Rank.class);
        statisticsMap.put(Rank.FIRST, 1);
        statisticsMap.put(Rank.SECOND, 0);
        statisticsMap.put(Rank.THIRD, 0);
        statisticsMap.put(Rank.FOURTH, 0);
        statisticsMap.put(Rank.FIFTH, 1);
        statisticsMap.put(Rank.NONE, 3);

        LottoWinningStatistics statistics = new LottoWinningStatistics(statisticsMap);

        assertThat(statistics).isNotNull();
    }

    @DisplayName("당첨 통계를 반환한다")
    @Test
    void getStatistics() {
        Map<Rank, Integer> statisticsMap = new EnumMap<>(Rank.class);
        statisticsMap.put(Rank.FIRST, 1);
        statisticsMap.put(Rank.SECOND, 0);
        statisticsMap.put(Rank.THIRD, 0);
        statisticsMap.put(Rank.FOURTH, 0);
        statisticsMap.put(Rank.FIFTH, 1);
        statisticsMap.put(Rank.NONE, 3);
        LottoWinningStatistics statistics = new LottoWinningStatistics(statisticsMap);

        Map<Rank, Integer> result = statistics.getStatistics();

        assertThat(result.get(Rank.FIRST)).isEqualTo(1);
        assertThat(result.get(Rank.FIFTH)).isEqualTo(1);
    }

    @DisplayName("수익률을 계산한다")
    @Test
    void calculateProfitRate() {
        Map<Rank, Integer> statisticsMap = new EnumMap<>(Rank.class);
        statisticsMap.put(Rank.FIRST, 0);
        statisticsMap.put(Rank.SECOND, 0);
        statisticsMap.put(Rank.THIRD, 0);
        statisticsMap.put(Rank.FOURTH, 0);
        statisticsMap.put(Rank.FIFTH, 1);  // 5,000원
        statisticsMap.put(Rank.NONE, 7);
        LottoWinningStatistics statistics = new LottoWinningStatistics(statisticsMap);
        int purchaseAmount = 8000;

        double profitRate = statistics.calculateProfitRate(purchaseAmount);

        assertThat(profitRate).isEqualTo(62.5);
    }

    @DisplayName("1등 당첨 시 수익률을 계산한다")
    @Test
    void calculateProfitRateWithFirstRank() {
        Map<Rank, Integer> statisticsMap = new EnumMap<>(Rank.class);
        statisticsMap.put(Rank.FIRST, 1);  // 2,000,000,000원
        statisticsMap.put(Rank.SECOND, 0);
        statisticsMap.put(Rank.THIRD, 0);
        statisticsMap.put(Rank.FOURTH, 0);
        statisticsMap.put(Rank.FIFTH, 0);
        statisticsMap.put(Rank.NONE, 0);
        LottoWinningStatistics statistics = new LottoWinningStatistics(statisticsMap);
        int purchaseAmount = 1000;

        double profitRate = statistics.calculateProfitRate(purchaseAmount);

        assertThat(profitRate).isEqualTo(200_000_000.0);
    }

    @DisplayName("전부 낙첨 시 수익률은 0이다")
    @Test
    void calculateProfitRateWhenAllLose() {
        Map<Rank, Integer> statisticsMap = new EnumMap<>(Rank.class);
        statisticsMap.put(Rank.FIRST, 0);
        statisticsMap.put(Rank.SECOND, 0);
        statisticsMap.put(Rank.THIRD, 0);
        statisticsMap.put(Rank.FOURTH, 0);
        statisticsMap.put(Rank.FIFTH, 0);
        statisticsMap.put(Rank.NONE, 5);
        LottoWinningStatistics statistics = new LottoWinningStatistics(statisticsMap);
        int purchaseAmount = 5000;

        double profitRate = statistics.calculateProfitRate(purchaseAmount);

        assertThat(profitRate).isEqualTo(0.0);
    }
}