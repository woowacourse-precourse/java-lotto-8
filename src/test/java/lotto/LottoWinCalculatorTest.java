package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.EnumMap;
import java.util.List;
import org.junit.jupiter.api.Test;

public class LottoWinCalculatorTest {

    private final LottoWinCalculator calculator = new LottoWinCalculator();

    @Test
    void calculateStatistics는_여러_장_구매시_각_Rank의_개수를_정확히_집계한다() {

        Lotto winning = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonus = 7;

        Lotto t1_third = new Lotto(List.of(1, 2, 3, 4, 5, 45));
        Lotto t2_second = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        Lotto t3_fifth = new Lotto(List.of(1, 2, 3, 40, 41, 42));
        Lotto t4_fifth2 = new Lotto(List.of(1, 2, 3, 43, 44, 45));
        Lotto t5_none = new Lotto(List.of(10, 11, 12, 13, 14, 15));
        Lotto t6_fourth = new Lotto(List.of(1, 2, 3, 4, 44, 45));

        List<Lotto> purchased = List.of(t1_third, t2_second, t3_fifth, t4_fifth2, t5_none, t6_fourth);

        EnumMap<Rank, Integer> stats = calculator.calculateStatistics(purchased, winning, bonus);

        assertThat(stats.get(Rank.FIRST)).isZero();
        assertThat(stats.get(Rank.SECOND)).isEqualTo(1);
        assertThat(stats.get(Rank.THIRD)).isEqualTo(1);
        assertThat(stats.get(Rank.FOURTH)).isEqualTo(1);
        assertThat(stats.get(Rank.FIFTH)).isEqualTo(2);
        assertThat(stats.get(Rank.NONE)).isEqualTo(1);
    }
}
