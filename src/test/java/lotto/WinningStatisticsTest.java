package lotto;

import lotto.domain.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class WinningStatisticsTest {

    @DisplayName("당첨 통계를 계산한다.")
    @Test
    void whenCalculateStatistics_thenReturnCorrectCounts() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers winningNumbers = new WinningNumbers(winningLotto, 7);

        List<Lotto> tickets = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),  // 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),  // 2등
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),  // 3등
                new Lotto(List.of(1, 2, 3, 4, 10, 11)) // 4등
        );
        LottoTickets lottoTickets = new LottoTickets(tickets);
        Money purchaseAmount = new Money(4000);

        WinningStatistics statistics = new WinningStatistics(lottoTickets, winningNumbers, purchaseAmount);

        assertThat(statistics.getCount(Rank.FIRST)).isEqualTo(1);
        assertThat(statistics.getCount(Rank.SECOND)).isEqualTo(1);
        assertThat(statistics.getCount(Rank.THIRD)).isEqualTo(1);
        assertThat(statistics.getCount(Rank.FOURTH)).isEqualTo(1);
    }

    @DisplayName("총 상금을 계산한다.")
    @Test
    void whenCalculateTotalPrize_thenReturnSum() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers winningNumbers = new WinningNumbers(winningLotto, 7);

        List<Lotto> tickets = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),  // 3등 (1,500,000원)
                new Lotto(List.of(1, 2, 3, 4, 10, 11)) // 4등 (50,000원)
        );
        LottoTickets lottoTickets = new LottoTickets(tickets);
        Money purchaseAmount = new Money(2000);

        WinningStatistics statistics = new WinningStatistics(lottoTickets, winningNumbers, purchaseAmount);

        assertThat(statistics.getTotalPrize()).isEqualTo(1_550_000);
    }

    @DisplayName("수익률을 계산한다.")
    @Test
    void whenCalculateProfitRate_thenReturnPercentage() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers winningNumbers = new WinningNumbers(winningLotto, 7);

        List<Lotto> tickets = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 8))  // 3등 (1,500,000원)
        );
        LottoTickets lottoTickets = new LottoTickets(tickets);
        Money purchaseAmount = new Money(8000);  // 8,000원 구입

        WinningStatistics statistics = new WinningStatistics(lottoTickets, winningNumbers, purchaseAmount);

        assertThat(statistics.getProfitRate()).isEqualTo(18750.0);  // 1,500,000 / 8,000 * 100
    }
}
