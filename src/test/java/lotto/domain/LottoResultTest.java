package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.*;

class LottoResultTest {

    @Test
    @DisplayName("통계 집계 및 수익률 계산")
    void statistics_and_roi() {
        WinningLotto winning = new WinningLotto(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), 7);

        // 구매 로또: 5등 1개 + 나머지 꽝 3개 (= 총 4장)
        List<Lotto> purchased = List.of(
                new Lotto(List.of(1, 2, 3, 11, 12, 13)), // 5등 (3개 일치)
                new Lotto(List.of(10, 11, 12, 13, 14, 15)), // MISS
                new Lotto(List.of(16, 17, 18, 19, 20, 21)), // MISS
                new Lotto(List.of(22, 23, 24, 25, 26, 27))  // MISS
        );

        LottoResult result = new LottoResult(purchased, winning);

        Map<Prize, Integer> stats = result.getStatistics();
        assertThat(stats.getOrDefault(Prize.FIFTH, 0)).isEqualTo(1);
        assertThat(stats.getOrDefault(Prize.MISS, 0)).isEqualTo(3);

        double roi = result.calculateROI(4000);
        assertThat(roi).isEqualTo(125.0);
    }
}
