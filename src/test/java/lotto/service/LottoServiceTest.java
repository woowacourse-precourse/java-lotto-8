package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("로또 서비스 (LottoService)")
class LottoServiceTest {

    @Test
    @DisplayName("여러 로또의 당첨 결과를 집계할 수 있다")
    void shouldCalculateResults() {
        // Given
        LottoService service = new LottoService();
        WinningLotto winning = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), // 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)), // 2등
                new Lotto(List.of(1, 2, 3, 4, 5, 8)), // 3등
                new Lotto(List.of(1, 2, 3, 4, 9, 10)) // 4등
        );

        // When
        Map<Rank, Integer> result = service.calculateResults(lottos, winning);

        // Then
        assertThat(result.get(Rank.FIRST)).isEqualTo(1);
        assertThat(result.get(Rank.SECOND)).isEqualTo(1);
        assertThat(result.get(Rank.THIRD)).isEqualTo(1);
        assertThat(result.get(Rank.FOURTH)).isEqualTo(1);
    }

    @Test
    @DisplayName("당첨 금액을 기준으로 수익률을 계산한다")
    void shouldCalculateProfitRate() {
        // Given
        LottoService service = new LottoService();
        Map<Rank, Integer> results = Map.of(
                Rank.FIRST, 1,
                Rank.SECOND, 0,
                Rank.THIRD, 0,
                Rank.FOURTH, 0,
                Rank.FIFTH, 0,
                Rank.MISS, 0
        );

        int purchaseAmount = 8000;

        // When
        double rate = service.calculateProfitRate(results, purchaseAmount);

        // Then
        assertThat(rate).isEqualTo(25000000.0);
    }
}
