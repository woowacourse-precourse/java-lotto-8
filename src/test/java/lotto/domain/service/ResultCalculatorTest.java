package lotto.domain.service;

import lotto.domain.model.Lotto;
import lotto.domain.model.Rank;
import lotto.domain.model.WinningLotto;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class ResultCalculatorTest {

    @Test
    void 당첨_결과가_정상적으로_계산된다() {
        List<Lotto> tickets = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), // 6개 일치
                new Lotto(List.of(1, 2, 3, 4, 5, 7)), // 5개+보너스
                new Lotto(List.of(1, 2, 3, 8, 9, 10)) // 3개 일치
        );

        WinningLotto winning = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Map<Rank, Integer> result = ResultCalculator.calculate(tickets, winning);

        assertThat(result.get(Rank.FIRST)).isEqualTo(1);
        assertThat(result.get(Rank.SECOND)).isEqualTo(1);
        assertThat(result.get(Rank.FIFTH)).isEqualTo(1);
    }

    @Test
    void 수익률이_올바르게_계산된다() {
        Map<Rank, Integer> result = Map.of(
                Rank.FIRST, 1,
                Rank.SECOND, 0,
                Rank.THIRD, 0,
                Rank.FOURTH, 0,
                Rank.FIFTH, 0,
                Rank.NONE, 0
        );
        double rate = ResultCalculator.calculateProfitRate(result, 8000);
        assertThat(rate).isGreaterThan(10000.0); // 2_000_000_000 / 8000 = 25000000퍼
    }
}