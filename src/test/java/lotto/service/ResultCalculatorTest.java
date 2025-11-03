package lotto.service;

import static org.assertj.core.api.Assertions.*;
import java.util.List;
import java.util.Map;

import lotto.Lotto;
import lotto.domain.WinningNumbers;
import lotto.type.Rank;
import org.junit.jupiter.api.Test;

class ResultCalculatorTest {
    @Test
    void 등수_집계_및_수익률() {
        var calc = new ResultCalculator();
        var winning = new WinningNumbers(List.of(1,2,3,4,5,6), 7);
        var tickets = List.of(
                new Lotto(List.of(1,2,3,10,20,30)), // 3개 -> 5등
                new Lotto(List.of(1,2,3,4,8,9))     // 4개 -> 4등
        );
        Map<Rank, Long> tally = calc.tally(tickets, winning);
        assertThat(tally.getOrDefault(Rank.FIFTH, 0L)).isEqualTo(1L);
        assertThat(tally.getOrDefault(Rank.FOURTH, 0L)).isEqualTo(1L);

        long total = calc.totalPrize(tally);
        assertThat(total).isEqualTo(5_000 + 50_000);

        String yield = calc.yieldPercent(total, 2_000);
        assertThat(yield).isEqualTo("2750.0%");
    }
}
