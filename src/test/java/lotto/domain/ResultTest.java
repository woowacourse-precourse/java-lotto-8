package lotto.domain;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

public class ResultTest {
    @Test
    void 등수_집계_및_상금_합삽() {
        WinningNumbers winning = WinningNumbers.of(Set.of(1,2,3,4,5,6)).withBonus(7);
        List<Lotto> tickets = List.of(
                new Lotto(List.of(1,2,3,7,8,9)), // 3개 일치 -> 5등
                new Lotto(List.of(1,2,3,4,5,7)), // 5개 일치 + 보너스 -> 2등
                new Lotto(List.of(10,11,12,13,14,15)) // 0개 일치 -> 꽝
        );
        Result r = Result.from(tickets, winning);

        assertThat(r.countOf(Rank.FIFTH)).isEqualTo(1);
        assertThat(r.countOf(Rank.SECOND)).isEqualTo(1);

        long expected = 5_000L + 30_000_000L;
        assertThat(r.totalPrize()).isEqualTo(expected);
    }
}
