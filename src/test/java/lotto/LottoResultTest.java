package lotto;

import lotto.model.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {

    @Test
    @DisplayName("당첨 통계를 올바르게 집계한다")
    void 당첨_통계를_올바르게_집계한다() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),      // 6개 일치 (1등)
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),      // 5개 일치 + 보너스 (2등)
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),      // 5개 일치 (3등)
                new Lotto(List.of(1, 2, 3, 4, 9, 10)),     // 4개 일치 (4등)
                new Lotto(List.of(1, 2, 3, 11, 12, 13)),   // 3개 일치 (5등)
                new Lotto(List.of(1, 2, 14, 15, 16, 17))   // 2개 일치 (당첨안됨)
        );
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        
        LottoResult result = new LottoResult(lottos, winningNumbers);
        Map<WinningRank, Integer> statistics = result.getStatistics();
        
        assertThat(statistics.get(WinningRank.FIRST)).isEqualTo(1);
        assertThat(statistics.get(WinningRank.SECOND)).isEqualTo(1);
        assertThat(statistics.get(WinningRank.THIRD)).isEqualTo(1);
        assertThat(statistics.get(WinningRank.FOURTH)).isEqualTo(1);
        assertThat(statistics.get(WinningRank.FIFTH)).isEqualTo(1);
        assertThat(statistics.get(WinningRank.NONE)).isEqualTo(1);
    }
    
    @Test
    @DisplayName("총 당첨 금액을 올바르게 계산한다")
    void 총_당첨_금액을_올바르게_계산한다() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),      // 1등: 2,000,000,000원
                new Lotto(List.of(1, 2, 3, 11, 12, 13))    // 5등: 5,000원
        );
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        
        LottoResult result = new LottoResult(lottos, winningNumbers);
        
        assertThat(result.getTotalPrize()).isEqualTo(2_000_005_000);
    }
    
    @Test
    @DisplayName("수익률을 올바르게 계산한다")
    void 수익률을_올바르게_계산한다() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 11, 12, 13))    // 5등: 5,000원
        );
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        int purchaseAmount = 1000;  // 1장 구매
        
        LottoResult result = new LottoResult(lottos, winningNumbers);
        double profitRate = result.calculateProfitRate(purchaseAmount);
        
        assertThat(profitRate).isEqualTo(500.0);  // (5000 / 1000) * 100 = 500%
    }
    
    @Test
    @DisplayName("당첨되지 않은 경우 수익률은 0이다")
    void 당첨되지_않은_경우_수익률은_0이다() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(10, 11, 12, 13, 14, 15)) // 당첨안됨
        );
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        int purchaseAmount = 1000;
        
        LottoResult result = new LottoResult(lottos, winningNumbers);
        double profitRate = result.calculateProfitRate(purchaseAmount);
        
        assertThat(profitRate).isEqualTo(0.0);
    }
}