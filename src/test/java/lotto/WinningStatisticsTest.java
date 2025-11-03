package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class WinningStatisticsTest {

  @Test
  @DisplayName("생성시 모든 Rank 카운트가 0으로 초기화되어야 한다")
  void initialize_all_ranks_with_zero() {
    // given
    WinningStatistics statistics = new WinningStatistics(10000);

    // when
    Map<Rank, Integer> results = statistics.getResults();

    // then
    assertThat(results).hasSize(Rank.values().length);
    assertThat(results.values()).allMatch(count -> count.equals(0));
  }

  @ParameterizedTest
  @ValueSource(ints = { 0, -1000, 999, 20001, 1500 })
  @DisplayName("올바르지 않은 구입 금액으로 생성 시 예외를 발생시켜야 한다")
  void throw_exception_when_invalid_money_is_passed(int money) {
    // givn
    // when
    // then
    assertThatThrownBy(() -> new WinningStatistics(money))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR]");
  }

  @Test
  @DisplayName("add: 여러 등수를 추가하면 각각 정확히 카운트되어야 한다")
  void add_multiple_ranks() {
    // given
    WinningStatistics statistics = new WinningStatistics(10000);

    // when
    statistics.add(Rank.FIFTH);
    statistics.add(Rank.FOURTH);
    statistics.add(Rank.FOURTH);
    statistics.add(Rank.THIRD);

    // then
    assertThat(statistics.getResults()).containsEntry(Rank.FIFTH, 1);
    assertThat(statistics.getResults()).containsEntry(Rank.FOURTH, 2);
    assertThat(statistics.getResults()).containsEntry(Rank.THIRD, 1);
  }

  @ParameterizedTest
  @MethodSource("provideRanks")
  @DisplayName("여러 등수를 추가했을때 총 상금을 정확히 계산해야 한다")
  void calculate_total_prize_with_multiple_ranks(List<Rank> ranks, long expectedTotalPrize) {
    // given
    WinningStatistics statistics = new WinningStatistics(10000);
    ranks.forEach(statistics::add);

    // when
    // then
    assertThat(statistics.getTotalPrize()).isEqualTo(expectedTotalPrize);
  }

  private static Stream<Arguments> provideRanks() {
    return Stream.of(
        Arguments.of(List.of(Rank.FIFTH), Rank.FIFTH.getPrize()),
        Arguments.of(List.of(Rank.FIFTH, Rank.FOURTH), Rank.FIFTH.getPrize() + Rank.FOURTH.getPrize()),
        Arguments.of(List.of(Rank.MISS, Rank.MISS, Rank.MISS), Rank.MISS.getPrize() * 3));
  }

  @ParameterizedTest
  @MethodSource("provideProfitRate")
  @DisplayName("총 상금을 구입 금액으로 나눈 수익률을 정확히 계산해야 한다")
  void calculate_profit_rate(List<Rank> ranks, int purchaseAmount, double expectedProfitRate) {
    // given
    WinningStatistics statistics = new WinningStatistics(purchaseAmount);
    ranks.forEach(statistics::add);

    // when
    // then
    System.out.println("statistics.getProfitRate(): " + statistics.getProfitRate());
    assertThat(statistics.getProfitRate()).isEqualTo(expectedProfitRate);
  }

  private static Stream<Arguments> provideProfitRate() {
    return Stream.of(
        Arguments.of(List.of(Rank.FIFTH), 8_000, 62.5),
        Arguments.of(List.of(Rank.MISS, Rank.MISS, Rank.MISS), 3_000, 0.0));
  }

}
