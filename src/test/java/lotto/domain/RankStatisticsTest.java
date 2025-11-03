package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class RankStatisticsTest {

    private RankStatistics rankStatistics;

    @BeforeEach
    void setUp() {
        rankStatistics = new RankStatistics();
    }

    @Test
    void 랭킹을_추가할_수_있다() {
        // given
        Rank rank = Rank.FOURTH;
        int expectedSize = 1;
        // when
        rankStatistics.add(rank);
        // then
        assertThat(rankStatistics.getStatistics()).containsEntry(rank, expectedSize);
    }

    @ParameterizedTest
    @MethodSource("provideRanksAndPurchasedAmount")
    void 수익률을_계산할_수_있다(List<Rank> ranks, int purchasedAmount,
                       double expectedProfitRate) {
        // given
        RankStatistics rankStatistics = new RankStatistics();
        ranks.forEach(rankStatistics::add);
        // when
        double profit = rankStatistics.calculateProfitRate(purchasedAmount);
        // then
        assertThat(profit).isEqualTo(expectedProfitRate);
    }

    private static Stream<Arguments> provideRanksAndPurchasedAmount() {
        return Stream.of(
                Arguments.of(List.of(Rank.FIRST), 1_000, 200000000.0),
                Arguments.of(List.of(Rank.SECOND), 10_000, 300000.0),
                Arguments.of(List.of(Rank.FIFTH, Rank.THIRD), 50_000, 3010.0),
                Arguments.of(List.of(Rank.FOURTH, Rank.FIFTH), 20_000, 275.0),
                Arguments.of(List.of(), 50_000, 0.0)
        );
    }
}
