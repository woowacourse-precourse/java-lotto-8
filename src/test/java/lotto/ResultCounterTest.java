package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class ResultCounterTest {
    @Test
    void countAndProfit() {
        Tickets t = Tickets.buy(8000, () -> List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers w = new WinningNumbers(List.of(1, 2, 3, 10, 11, 12), 7);
        ResultCounter c = ResultCounter.from(t, w);
        assertThat(c.count(Rank.FIFTH)).isEqualTo(1); // 각 티켓은 3개 일치
        assertThat(c.totalPrize()).isEqualTo(5_000L * 8);
        String rate = c.profitRate(8000);
        assertThat(rate).contains("총 수익률은 ");
    }
}