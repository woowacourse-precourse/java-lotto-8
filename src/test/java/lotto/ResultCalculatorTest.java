package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class ResultCalculatorTest {

    private final ResultCalculator calculator = new ResultCalculator();

    @DisplayName("로또 1개가 3개 일치하면 5등으로 계산된다.")
    @Test
    void calculateResults_fifth() {
        WinningNumbers winning = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 10, 11, 12));

        Map<Rank, Integer> result = calculator.calculateResults(List.of(lotto), winning);

        assertThat(result.get(Rank.FIFTH)).isEqualTo(1);
    }

    @DisplayName("총 수익률 계산 테스트")
    @Test
    void calculateProfitRate() {
        Map<Rank, Integer> results = Map.of(
                Rank.FIFTH, 1,
                Rank.FOURTH, 0,
                Rank.THIRD, 0,
                Rank.SECOND, 0,
                Rank.FIRST, 0
        );

        double profitRate = calculator.calculateProfitRate(results, 1000);
        assertThat(profitRate).isEqualTo(500.0);
    }
}
