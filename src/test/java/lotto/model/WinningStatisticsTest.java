package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

class WinningStatisticsTest {

    @Test
    void 등수별_집계를_기반으로_총_상금을_계산한다() {
        Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
        counts.put(Rank.FIRST, 1);
        counts.put(Rank.FIFTH, 2);

        WinningStatistics statistics = new WinningStatistics(counts, 8000);

        long expected = Rank.FIRST.getPrize() * 1L + Rank.FIFTH.getPrize() * 2L;
        assertThat(statistics.totalPrize()).isEqualTo(expected);
    }

    @Test
    void 총_수익률을_소수_첫째_자리까지_계산한다() {
        Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
        counts.put(Rank.FIFTH, 1);

        WinningStatistics statistics = new WinningStatistics(counts, 1000);

        assertThat(statistics.profitRate()).isEqualTo(new BigDecimal("500.0"));
    }

    @Test
    void 집계에_없는_둥수는_0으로_취급된다() {
        WinningStatistics statistics = new WinningStatistics(Map.of(), 1000);

        assertThat(statistics.getCount(Rank.FOURTH)).isZero();
    }
}
