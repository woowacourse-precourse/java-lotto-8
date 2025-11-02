package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class WinningStatisticsTest {

    @DisplayName("통계 객체를 생성한다")
    @Test
    void createWinningStatistics() {
        Map<Rank, Integer> stats = new EnumMap<>(Rank.class);
        stats.put(Rank.FIFTH, 1);
        stats.put(Rank.FOURTH, 0);
        stats.put(Rank.THIRD, 0);
        stats.put(Rank.SECOND, 0);
        stats.put(Rank.FIRST, 0);

        WinningStatistics winningStatistics = new WinningStatistics(stats);

        assertThat(winningStatistics.getCount(Rank.FIFTH)).isEqualTo(1);
    }

    @DisplayName("특정 등수의 당첨 개수를 조회한다")
    @Test
    void getCount() {
        Map<Rank, Integer> stats = new EnumMap<>(Rank.class);
        stats.put(Rank.FIFTH, 3);
        stats.put(Rank.FOURTH, 2);
        stats.put(Rank.THIRD, 1);
        stats.put(Rank.SECOND, 0);
        stats.put(Rank.FIRST, 0);

        WinningStatistics winningStatistics = new WinningStatistics(stats);

        assertThat(winningStatistics.getCount(Rank.FIFTH)).isEqualTo(3);
        assertThat(winningStatistics.getCount(Rank.FOURTH)).isEqualTo(2);
        assertThat(winningStatistics.getCount(Rank.THIRD)).isEqualTo(1);
        assertThat(winningStatistics.getCount(Rank.SECOND)).isEqualTo(0);
        assertThat(winningStatistics.getCount(Rank.FIRST)).isEqualTo(0);
    }

    @DisplayName("등수가 Map에 없으면 0을 반환한다")
    @Test
    void getCountWithMissingRank() {
        Map<Rank, Integer> stats = new EnumMap<>(Rank.class);
        stats.put(Rank.FIFTH, 1);

        WinningStatistics winningStatistics = new WinningStatistics(stats);

        assertThat(winningStatistics.getCount(Rank.FIRST)).isEqualTo(0);
        assertThat(winningStatistics.getCount(Rank.SECOND)).isEqualTo(0);
    }

    @DisplayName("총 당첨 금액을 계산한다")
    @Test
    void getTotalPrize() {
        Map<Rank, Integer> stats = new EnumMap<>(Rank.class);
        stats.put(Rank.FIFTH, 1);
        stats.put(Rank.FOURTH, 0);
        stats.put(Rank.THIRD, 0);
        stats.put(Rank.SECOND, 0);
        stats.put(Rank.FIRST, 0);

        WinningStatistics winningStatistics = new WinningStatistics(stats);

        assertThat(winningStatistics.getTotalPrize()).isEqualTo(5_000);
    }

    @DisplayName("다양한 등수의 총 당첨 금액을 계산한다")
    @Test
    void getTotalPrizeWithMultipleRanks() {
        Map<Rank, Integer> stats = new EnumMap<>(Rank.class);
        stats.put(Rank.FIFTH, 2);    // 5,000 * 2 = 10,000
        stats.put(Rank.FOURTH, 1);   // 50,000 * 1 = 50,000
        stats.put(Rank.THIRD, 0);
        stats.put(Rank.SECOND, 0);
        stats.put(Rank.FIRST, 0);

        WinningStatistics winningStatistics = new WinningStatistics(stats);

        assertThat(winningStatistics.getTotalPrize()).isEqualTo(60_000);
    }

    @DisplayName("1등이 포함된 총 당첨 금액을 계산한다")
    @Test
    void getTotalPrizeWithFirstRank() {
        Map<Rank, Integer> stats = new EnumMap<>(Rank.class);
        stats.put(Rank.FIFTH, 1);    // 5,000
        stats.put(Rank.FOURTH, 1);   // 50,000
        stats.put(Rank.THIRD, 1);    // 1,500,000
        stats.put(Rank.SECOND, 1);   // 30,000,000
        stats.put(Rank.FIRST, 1);    // 2,000,000,000

        WinningStatistics winningStatistics = new WinningStatistics(stats);

        assertThat(winningStatistics.getTotalPrize()).isEqualTo(2_031_555_000);
    }

    @DisplayName("당첨이 없으면 총 당첨 금액은 0이다")
    @Test
    void getTotalPrizeWithNoWinning() {
        Map<Rank, Integer> stats = new EnumMap<>(Rank.class);
        stats.put(Rank.NONE, 8);

        WinningStatistics winningStatistics = new WinningStatistics(stats);

        assertThat(winningStatistics.getTotalPrize()).isEqualTo(0);
    }

    @DisplayName("빈 통계의 총 당첨 금액은 0이다")
    @Test
    void getTotalPrizeWithEmptyStatistics() {
        Map<Rank, Integer> stats = new EnumMap<>(Rank.class);

        WinningStatistics winningStatistics = new WinningStatistics(stats);

        assertThat(winningStatistics.getTotalPrize()).isEqualTo(0);
    }

    @DisplayName("전체 통계를 조회한다")
    @Test
    void getStatistics() {
        Map<Rank, Integer> stats = new EnumMap<>(Rank.class);
        stats.put(Rank.FIFTH, 1);
        stats.put(Rank.FOURTH, 2);

        WinningStatistics winningStatistics = new WinningStatistics(stats);
        Map<Rank, Integer> result = winningStatistics.getStatistics();

        assertThat(result).containsEntry(Rank.FIFTH, 1);
        assertThat(result).containsEntry(Rank.FOURTH, 2);
    }

    @DisplayName("from 정적 팩토리 메서드로 객체를 생성한다")
    @Test
    void createWithFromMethod() {
        Map<Rank, Integer> stats = new EnumMap<>(Rank.class);
        stats.put(Rank.FIFTH, 3);

        WinningStatistics winningStatistics = WinningStatistics.from(stats);

        assertThat(winningStatistics.getCount(Rank.FIFTH)).isEqualTo(3);
    }

    @DisplayName("2등 1개의 총 당첨 금액을 계산한다")
    @Test
    void getTotalPrizeWithSecondRank() {
        Map<Rank, Integer> stats = new EnumMap<>(Rank.class);
        stats.put(Rank.SECOND, 1);

        WinningStatistics winningStatistics = new WinningStatistics(stats);

        assertThat(winningStatistics.getTotalPrize()).isEqualTo(30_000_000);
    }

    @DisplayName("3등 1개의 총 당첨 금액을 계산한다")
    @Test
    void getTotalPrizeWithThirdRank() {
        Map<Rank, Integer> stats = new EnumMap<>(Rank.class);
        stats.put(Rank.THIRD, 1);

        WinningStatistics winningStatistics = new WinningStatistics(stats);

        assertThat(winningStatistics.getTotalPrize()).isEqualTo(1_500_000);
    }

    @DisplayName("같은 등수가 여러 개 있을 때 총 당첨 금액을 계산한다")
    @Test
    void getTotalPrizeWithMultipleSameRank() {
        Map<Rank, Integer> stats = new EnumMap<>(Rank.class);
        stats.put(Rank.FIFTH, 5);  // 5,000 * 5 = 25,000

        WinningStatistics winningStatistics = new WinningStatistics(stats);

        assertThat(winningStatistics.getTotalPrize()).isEqualTo(25_000);
    }
}
