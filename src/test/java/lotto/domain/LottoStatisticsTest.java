package lotto.domain;

import lotto.Lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoStatisticsTest {

    @DisplayName("등급별 당첨 개수를 집계한다")
    @Test
    void 등급별_당첨_개수를_집계한다() {
        List<Lotto> lottos = Arrays.asList(
                new Lotto(Arrays.asList(1, 2, 3, 4, 5, 6)),
                new Lotto(Arrays.asList(1, 2, 3, 4, 5, 7)),
                new Lotto(Arrays.asList(1, 2, 3, 8, 9, 10)),
                new Lotto(Arrays.asList(11, 12, 13, 14, 15, 16))
        );
        LottoTickets tickets = new LottoTickets(lottos);
        WinningNumbers winningNumbers = new WinningNumbers(Arrays.asList(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber("7", winningNumbers);

        LottoStatistics statistics = new LottoStatistics(tickets, winningNumbers, bonusNumber);
        Map<Rank, Integer> rankCounts = new java.util.HashMap<>();
        statistics.forEachRank((rank, count) -> rankCounts.put(rank, count));

        assertThat(rankCounts.get(Rank.FIRST)).isEqualTo(1);
        assertThat(rankCounts.get(Rank.SECOND)).isEqualTo(1);
        assertThat(rankCounts.get(Rank.THIRD)).isEqualTo(0);
        assertThat(rankCounts.get(Rank.FOURTH)).isEqualTo(0);
        assertThat(rankCounts.get(Rank.FIFTH)).isEqualTo(1);
        assertThat(rankCounts.get(Rank.NONE)).isEqualTo(1);
    }

    @DisplayName("총 당첨 금액을 계산한다")
    @Test
    void 총_당첨_금액을_계산한다() {
        List<Lotto> lottos = Arrays.asList(
                new Lotto(Arrays.asList(1, 2, 3, 4, 5, 6))
        );
        LottoTickets tickets = new LottoTickets(lottos);
        WinningNumbers winningNumbers = new WinningNumbers(Arrays.asList(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber("7", winningNumbers);

        LottoStatistics statistics = new LottoStatistics(tickets, winningNumbers, bonusNumber);

        assertThat(statistics.calculateTotalPrize()).isEqualTo(2_000_000_000L);
    }

    @DisplayName("수익률을 소수점 둘째 자리에서 반올림하여 계산한다")
    @Test
    void 수익률을_소수점_둘째_자리에서_반올림하여_계산한다() {
        List<Lotto> lottos = Arrays.asList(
                new Lotto(Arrays.asList(1, 2, 3, 8, 9, 10))
        );
        LottoTickets tickets = new LottoTickets(lottos);
        WinningNumbers winningNumbers = new WinningNumbers(Arrays.asList(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber("7", winningNumbers);

        LottoStatistics statistics = new LottoStatistics(tickets, winningNumbers, bonusNumber);

        double profitRate = statistics.calculateProfitRate(1000);
        assertThat(profitRate).isEqualTo(500.0);
    }

    @DisplayName("수익률이 62.5%인 경우 올바르게 계산된다")
    @Test
    void 수익률이_625퍼센트인_경우_올바르게_계산된다() {
        List<Lotto> lottos = Arrays.asList(
                new Lotto(Arrays.asList(1, 2, 3, 8, 9, 10))
        );
        LottoTickets tickets = new LottoTickets(lottos);
        WinningNumbers winningNumbers = new WinningNumbers(Arrays.asList(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber("7", winningNumbers);

        LottoStatistics statistics = new LottoStatistics(tickets, winningNumbers, bonusNumber);

        double profitRate = statistics.calculateProfitRate(8000);
        assertThat(profitRate).isEqualTo(62.5);
    }
}

