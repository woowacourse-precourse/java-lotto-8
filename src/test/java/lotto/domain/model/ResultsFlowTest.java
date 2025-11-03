package lotto.domain.model;

import lotto.domain.model.result.PrizeTotal;
import lotto.domain.model.result.ProfitRate;
import lotto.domain.model.result.RankTally;
import lotto.domain.model.result.Results;
import lotto.domain.policy.DefaultRankingPolicy;
import lotto.domain.policy.RankingPolicy;
import lotto.domain.rule.Rank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

public class ResultsFlowTest {

    private final RankingPolicy policy = new DefaultRankingPolicy();

    @DisplayName("모든 티켓을 판정하여 등수별 개수를 집계하고 누락 등수는 0으로 보정")
    @Test
    void rankTally_thenCountsEveryRankAndFillsMissingWithZero() {
        // given
        var winningNumbers = WinningNumbers.of(List.of(1, 2, 3, 4, 5, 6) , 7);
        var tickets = Tickets.from(List.of(
                // 6개 일치 -> 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                // 5개 일치 -> 2등 (보너스: 7)
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),
                // 5개만 일치 -> 3등
                new Lotto(List.of(1, 2, 3, 4, 5, 45)),
                // 4개 일치 -> 4등
                new Lotto(List.of(1, 2, 3, 4, 45, 44)),
                // 3개 일치 -> 5등
                new Lotto(List.of(1, 2, 3, 45, 44, 43)),
                // 그 외 -> 꽝
                new Lotto(List.of(1, 2, 45, 44, 43, 42))
        ));
        RankTally tally = RankTally.from(tickets, winningNumbers, policy);

        // then
        assertThat(tally.asMap()).hasSize(Rank.values().length);
        assertThat(tally.countOf(Rank.FIRST)).isEqualTo(1);
        assertThat(tally.countOf(Rank.SECOND)).isEqualTo(1);
        assertThat(tally.countOf(Rank.THIRD)).isEqualTo(1);
        assertThat(tally.countOf(Rank.FOURTH)).isEqualTo(1);
        assertThat(tally.countOf(Rank.FIFTH)).isEqualTo(1);
        assertThat(tally.countOf(Rank.MISS)).isEqualTo(1);
    }

    @DisplayName("등수별 개수 맵을 바탕으로 총 상금을 합산")
    @Test
    void givenRankCounts_whenPrizeTotalCalculated_thenSumAllPrize() {
        // given
        var winningNumbers = WinningNumbers.of(List.of(1, 2, 3, 4, 5, 6), 7);
        var tickets = Tickets.from(List.of(
                // 6개 일치 -> 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                // 5개 일치 -> 2등 (보너스: 7)
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),
                // 5개만 일치 -> 3등
                new Lotto(List.of(1, 2, 3, 4, 5, 45)),
                // 4개 일치 -> 4등
                new Lotto(List.of(1, 2, 3, 4, 45, 44)),
                // 3개 일치 -> 5등
                new Lotto(List.of(1, 2, 3, 45, 44, 43)),
                // 그 외 -> 꽝
                new Lotto(List.of(1, 2, 45, 44, 43, 42))
        ));
        RankTally tally = RankTally.from(tickets, winningNumbers, policy);

        // when
        PrizeTotal total = PrizeTotal.from(tally.asMap());

        // then
        long expected = Rank.FIRST.getPrize()
                + Rank.SECOND.getPrize()
                + Rank.THIRD.getPrize()
                + Rank.FOURTH.getPrize()
                + Rank.FIFTH.getPrize();
        assertThat(total.getAmount()).isEqualTo(expected);
    }

    @DisplayName("구매 금액이 0 이하면 0.0%를 반환한다(scale = 1)")
    @Test
    void givenZeroOrNegativePurchase_whenProfitCalculated_thenReturnZeroPointZeroPercent() {
        // given
        long totalPrize = 123456L;

        // when
        BigDecimal zero1 = ProfitRate.of(totalPrize, 0L).getPercent();
        BigDecimal zero2 = ProfitRate.of(totalPrize, -1L).getPercent();

        // then
        assertThat(zero1).isEqualTo(new BigDecimal("0.0"));
        assertThat(zero2).isEqualTo(new BigDecimal("0.0"));
    }

    @DisplayName("세기 -> 합산 -> 수익률을 조립해 조회 전용 API로 제공")
    @Test
    void givenTicketsAndWinning_whenResultsBuilt_theAggregatesCountsTotalAndProfit() {
        // given
        var winning = WinningNumbers.of(List.of(1, 2, 3, 4, 5, 6), 7);
        var tickets = Tickets.from(List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),       // 1등
                new Lotto(List.of(7, 8, 9, 10, 11, 12))     // 꽝
        ));
        long purchase = 2000L;

        // when
        Results results = Results.from(tickets, winning, policy, purchase);

        //then
        assertThat(results.countOf(Rank.FIRST)).isEqualTo(1);
        assertThat(results.countOf(Rank.MISS)).isEqualTo(1);
        assertThat(results.totalPrize()).isEqualTo(Rank.FIRST.getPrize());
        assertThat(results.profitRatePercent()).isEqualTo(new BigDecimal("100000000.0"));


    }
}
