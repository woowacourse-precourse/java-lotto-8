package lotto.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class LottoResultCalculatorTest {

    @DisplayName("로또 결과를 일치 개수별로 정확히 계산한다.")
    @Test
    void 로또_결과를_정확히_계산한다() {
        LottoResultCalculator calculator = new LottoResultCalculator();
        Lotto ticket1 = new Lotto(List.of(1, 2, 3, 4, 5, 6)); // 6개 일치 → 1등
        Lotto ticket2 = new Lotto(List.of(1, 2, 3, 4, 5, 7)); // 5개 + 보너스 → 2등
        Lotto ticket3 = new Lotto(List.of(1, 2, 3, 4, 5, 8)); // 5개 일치 → 3등
        Lotto ticket4 = new Lotto(List.of(1, 2, 3, 4, 9, 10)); // 4개 → 4등
        Lotto ticket5 = new Lotto(List.of(1, 2, 3, 11, 12, 13)); // 3개 → 5등
        Lotto ticket6 = new Lotto(List.of(10, 20, 30, 40, 41, 42)); // 0개 → MISS

        WinningNumbers winning = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        List<Lotto> tickets = List.of(ticket1, ticket2, ticket3, ticket4, ticket5, ticket6);

        LottoResult result = calculator.calculate(tickets, winning);
        Map<LottoRank, Integer> rankCount = result.getRankCount();

        assertThat(rankCount.get(LottoRank.FIRST)).isEqualTo(1);
        assertThat(rankCount.get(LottoRank.SECOND)).isEqualTo(1);
        assertThat(rankCount.get(LottoRank.THIRD)).isEqualTo(1);
        assertThat(rankCount.get(LottoRank.FOURTH)).isEqualTo(1);
        assertThat(rankCount.get(LottoRank.FIFTH)).isEqualTo(1);
        assertThat(rankCount.get(LottoRank.MISS)).isEqualTo(1);
    }

    @DisplayName("수익률을 정확히 계산한다.")
    @Test
    void 수익률을_정확히_계산한다() {
        LottoResultCalculator calculator = new LottoResultCalculator();
        Lotto ticket = new Lotto(List.of(1, 2, 3, 4, 5, 6)); // 1등
        WinningNumbers winning = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);

        LottoResult result = calculator.calculate(List.of(ticket), winning);
        double profitRate = result.getProfitRate();

        // (2,000,000,000 / 1,000) * 100 = 200000000.0
        assertThat(profitRate).isEqualTo(200000000.0);
    }
}
