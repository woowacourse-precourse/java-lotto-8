package lotto.service;

import lotto.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.*;

class ResultCalculatorTest {

    @Test
    void 등수별_집계가_정확하다() {
        ResultCalculator rc = new ResultCalculator();
        WinningNumbers w = new WinningNumbers(List.of(1,2,3,4,5,6), 7);
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1,2,3,14,22,45)), // FIFTH
                new Lotto(List.of(1,2,3,4,5,6)),    // FIRST
                new Lotto(List.of(1,2,3,4,8,7))     // FOURTH (보너스는 2등 판별에만 영향)
        );
        Map<Rank, Integer> tally = rc.tally(lottos, w);
        assertThat(tally.getOrDefault(Rank.FIRST,0)).isEqualTo(1);
        assertThat(tally.getOrDefault(Rank.FOURTH,0)).isEqualTo(1);
        assertThat(tally.getOrDefault(Rank.FIFTH,0)).isEqualTo(1);
    }

    @Test
    void 수익률_반올림이_정확하다() {
        ResultCalculator rc = new ResultCalculator();
        WinningNumbers w = new WinningNumbers(List.of(1,2,3,4,5,6), 7);
        Map<Rank, Integer> tally = rc.tally(List.of(
                new Lotto(List.of(1,2,3,14,22,45)) // FIFTH = 5,000
        ), w);
        String rate = rc.profitRate(tally, 8000);
        assertThat(rate).isEqualTo("62.5%");
    }
}
