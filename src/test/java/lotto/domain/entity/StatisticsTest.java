package lotto.domain.entity;


import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StatisticsTest {
    @Test
    @DisplayName("Rank를 추가하면 해당 등수의 개수가 증가한다.")
    void 통계_카운트_증가() {
        // given
        Statistics stats = new Statistics();
        stats.add(Rank.FIFTH);
        stats.add(Rank.FIFTH);
        stats.add(Rank.THIRD);

        // when
        Map<Rank, Integer> counts = stats.getCounts();

        // then
        assertThat(counts.get(Rank.FIFTH)).isEqualTo(2);
        assertThat(counts.get(Rank.THIRD)).isEqualTo(1);
    }

    @Test
    @DisplayName("총 상금 합계가 올바르게 계산된다.")
    void 총상금_합계() {
        // given
        Statistics stats = new Statistics();
        stats.add(Rank.FIFTH);
        stats.add(Rank.THIRD);

        // when & then
        assertThat(stats.totalPrize()).isEqualTo(1_505_000L);
    }
}