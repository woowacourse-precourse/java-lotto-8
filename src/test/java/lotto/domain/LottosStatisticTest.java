package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.EnumMap;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottosStatisticTest {

    @Test
    @DisplayName("당첨되지 않은 등수는 0개로 반환되어야 한다")
    void shouldReturnZero_whenRankNotWon() {
        // given
        Map<Rank, Integer> rankCounts = new EnumMap<>(Rank.class);
        LottosStatistic statistic = new LottosStatistic(rankCounts);

        // when
        int count = statistic.getCount(Rank.FIRST);

        // then
        assertThat(count).isZero();
    }

    @Test
    @DisplayName("당첨된 등수는 정확한 개수를 반환해야 한다")
    void shouldReturnCorrectCount_whenRankWon() {
        // given
        Rank rank = Rank.FIRST;
        int rankCount = 3;
        Map<Rank, Integer> rankCounts = new EnumMap<>(Rank.class);
        rankCounts.put(rank, rankCount);
        LottosStatistic statistic = new LottosStatistic(rankCounts);

        // when
        int count = statistic.getCount(rank);

        // then
        assertThat(count).isEqualTo(rankCount);
    }

    @Test
    @DisplayName("총 상금과 구입 금액으로 수익률을 정확히 계산해야 한다")
    void shouldCalculateProfitRateCorrectly_givenSpentMoney() {
        // given
        Map<Rank, Integer> rankCounts = new EnumMap<>(Rank.class);
        rankCounts.put(Rank.FIRST, 1);
        rankCounts.put(Rank.FIFTH, 3);
        LottosStatistic statistic = new LottosStatistic(rankCounts);

        long totalPrize = Rank.FIRST.prize() + Rank.FIFTH.prize() * 3L;
        Money spentMoney = new Money(8000);
        ProfitRate expected = ProfitRate.from(totalPrize, spentMoney);

        // when
        ProfitRate calculated = statistic.calculateProfitRate(spentMoney);

        // then
        assertThat(calculated).isEqualTo(expected);
    }
}
