package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class WinningStatisticsTest {
    @Test
    @DisplayName("당첨 통계를 정확하게 집계한다")
    void winning_statistics() {
        List<Lotto> lottoList = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),  // 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),  // 2등 (보너스 7 일치)
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),  // 3등
                new Lotto(List.of(1, 2, 3, 4, 10, 11)), // 4등
                new Lotto(List.of(1, 2, 3, 10, 11, 12)) // 5등
        );
        Lottos lottos = new Lottos(lottoList);
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        WinningStatistics statistics = new WinningStatistics(lottos, winningNumbers, bonusNumber);

        assertThat(statistics.countByRank(Rank.FIRST)).isEqualTo(1);
        assertThat(statistics.countByRank(Rank.SECOND)).isEqualTo(1);
        assertThat(statistics.countByRank(Rank.THIRD)).isEqualTo(1);
        assertThat(statistics.countByRank(Rank.FOURTH)).isEqualTo(1);
        assertThat(statistics.countByRank(Rank.FIFTH)).isEqualTo(1);
    }

    @Test
    @DisplayName("총 당첨 금액을 정확하게 계산한다")
    void total_prize() {
        List<Lotto> lottoList = List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12)), // 5등 - 5,000원
                new Lotto(List.of(1, 2, 3, 4, 10, 11)),  // 4등 - 50,000원
                new Lotto(List.of(10, 11, 12, 13, 14, 15)) // 낙첨 - 0원
        );
        Lottos lottos = new Lottos(lottoList);
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        WinningStatistics statistics = new WinningStatistics(lottos, winningNumbers, bonusNumber);

        assertThat(statistics.getTotalPrize()).isEqualTo(55_000);
    }
}

