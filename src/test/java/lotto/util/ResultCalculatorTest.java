package lotto.util;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import lotto.model.Lotto;
import lotto.model.Rank;
import lotto.model.WinningLotto;
import org.junit.jupiter.api.Test;

public class ResultCalculatorTest {
    @Test
    void 당첨_통계_계산() {
        List<Lotto> tickets = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),    // 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),    // 2등 (보너스)
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),    // 3등
                new Lotto(List.of(1, 2, 3, 4, 10, 11)),  // 4등
                new Lotto(List.of(1, 2, 3, 12, 13, 14))  // 5등
        );
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);

        Map<Rank, Integer> result = ResultCalculator.calculate(tickets, winningLotto);

        assertThat(result.get(Rank.FIRST)).isEqualTo(1);
        assertThat(result.get(Rank.SECOND)).isEqualTo(1);
        assertThat(result.get(Rank.THIRD)).isEqualTo(1);
        assertThat(result.get(Rank.FOURTH)).isEqualTo(1);
        assertThat(result.get(Rank.FIFTH)).isEqualTo(1);
    }

    @Test
    void 미당첨만_있는_경우() {
        List<Lotto> tickets = List.of(
                new Lotto(List.of(10, 11, 12, 13, 14, 15)),
                new Lotto(List.of(20, 21, 22, 23, 24, 25))
        );
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);

        Map<Rank, Integer> result = ResultCalculator.calculate(tickets, winningLotto);

        assertThat(result.get(Rank.FIRST)).isEqualTo(0);
        assertThat(result.get(Rank.SECOND)).isEqualTo(0);
    }

    @Test
    void 수익률_계산_소수점_둘째_자리_반올림() {
        Map<Rank, Integer> result = Map.of(
                Rank.FIFTH, 1,  // 5,000원
                Rank.FOURTH, 0,
                Rank.THIRD, 0,
                Rank.SECOND, 0,
                Rank.FIRST, 0
        );

        double profitRate = ResultCalculator.calculateProfitRate(result, 8000);

        assertThat(profitRate).isEqualTo(62.5);
    }

    @Test
    void 수익률_100퍼센트_초과() {
        Map<Rank, Integer> result = Map.of(
                Rank.FIFTH, 0,
                Rank.FOURTH, 0,
                Rank.THIRD, 1,  // 1,500,000원
                Rank.SECOND, 0,
                Rank.FIRST, 0
        );

        double profitRate = ResultCalculator.calculateProfitRate(result, 8000);

        assertThat(profitRate).isEqualTo(18750.0);
    }
}
