package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class ResultCounterTest {
    @Test
    void countAndProfit() {
        // ✅ 8장 모두 같은 번호로 생성
        Tickets t = Tickets.buy(8000, () -> List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers w = new WinningNumbers(List.of(1, 2, 3, 10, 11, 12), 7);
        ResultCounter c = ResultCounter.from(t, w);

        // ✅ 8장 모두 3개 일치 = 8개
        assertThat(c.count(Rank.FIFTH)).isEqualTo(8);  // 1 → 8로 수정!

        // ✅ 5,000원 × 8장 = 40,000원
        assertThat(c.totalPrize()).isEqualTo(5_000L * 8);

        // ✅ 수익률 계산
        String rate = c.profitRate(8000);
        assertThat(rate).contains("총 수익률은 ");
    }
}