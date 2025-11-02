package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class StatisticsCalculatorTest {
    private final Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
    private final WinningLotto winningLotto = new WinningLotto(winningNumbers, 7); // 보너스 7
    private final StatisticsCalculator calculator = new StatisticsCalculator();

    @Test
    @DisplayName("로또 목록과 당첨 번호로 정확한 통계를 계산한다.")
    void calculateStatistics() {
        List<Lotto> userLottos = List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12)), // 5등
                new Lotto(List.of(1, 2, 3, 4, 10, 11)), // 4등
                new Lotto(List.of(1, 2, 3, 4, 5, 10)), // 3등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),  // 2등
                new Lotto(List.of(1, 2, 3, 4, 5, 6))   // 1등
        );

        LottoResult result = calculator.calculate(userLottos, winningLotto);
        Map<Rank, Integer> stats = result.getStatistics();

        assertThat(stats.get(Rank.FIRST)).isEqualTo(1);
        assertThat(stats.get(Rank.SECOND)).isEqualTo(1);
        assertThat(stats.get(Rank.THIRD)).isEqualTo(1);
        assertThat(stats.get(Rank.FOURTH)).isEqualTo(1);
        assertThat(stats.get(Rank.FIFTH)).isEqualTo(1);
        assertThat(stats.get(Rank.MISS)).isEqualTo(0);
    }

    @Test
    @DisplayName("수익률을 정확하게 계산한다 (예시: 8000원 투자, 5000원 당첨).")
    void calculateProfitRate_Example1() {
        // 5등 (5,000원) 1개 당첨
        List<Lotto> userLottos = List.of(new Lotto(List.of(1, 2, 3, 10, 11, 12)));
        long purchaseAmount = 8000L;

        LottoResult result = calculator.calculate(userLottos, winningLotto);

        // (5000 / 8000) * 100 = 62.5
        assertThat(result.calculateProfitRate(purchaseAmount)).isEqualTo(62.5);
    }

    @Test
    @DisplayName("수익률 계산 시 0으로 나누는 경우 0.0을 반환한다.")
    void calculateProfitRate_DividedByZero() {
        List<Lotto> userLottos = List.of();
        long purchaseAmount = 0L;

        LottoResult result = calculator.calculate(userLottos, winningLotto);

        assertThat(result.calculateProfitRate(purchaseAmount)).isEqualTo(0.0);
    }
}
