package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.WinningGrade;
import lotto.domain.WinningResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class WinningServiceTest {
    private final WinningService winningService = new WinningService();

    @Test
    void 로또들과_당첨번호를_비교하여_당첨_결과를_계산한다() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;
        
        List<Lotto> lottos = List.of(
            new Lotto(List.of(1, 2, 3, 7, 8, 9)),  // 3개 일치 (5등)
            new Lotto(List.of(1, 2, 3, 4, 8, 9)),  // 4개 일치 (4등)
            new Lotto(List.of(1, 2, 3, 4, 5, 9)),  // 5개 일치 (3등)
            new Lotto(List.of(1, 2, 3, 4, 5, 7))   // 5개 + 보너스 일치 (2등)
        );
        
        WinningResult result = winningService.calculateResults(lottos, winningLotto, bonusNumber);
        
        assertThat(result.getCount(WinningGrade.FIFTH)).isEqualTo(1);
        assertThat(result.getCount(WinningGrade.FOURTH)).isEqualTo(1);
        assertThat(result.getCount(WinningGrade.THIRD)).isEqualTo(1);
        assertThat(result.getCount(WinningGrade.SECOND)).isEqualTo(1);
    }

    @Test
    void 수익률을_올바르게_계산한다() {
        long totalPrize = 5_000;
        int purchaseAmount = 8_000;
        
        double profitRate = winningService.calculateProfitRate(totalPrize, purchaseAmount);
        
        assertThat(profitRate).isEqualTo(62.5);
    }

    @Test
    void 수익률은_소수점_둘째_자리에서_반올림된다() {
        long totalPrize = 10_000;
        int purchaseAmount = 3_000;
        
        double profitRate = winningService.calculateProfitRate(totalPrize, purchaseAmount);
        
        assertThat(profitRate).isEqualTo(333.3);
    }

    @Test
    void 구입_금액이_0이면_수익률은_0이다() {
        double profitRate = winningService.calculateProfitRate(1000, 0);
        
        assertThat(profitRate).isEqualTo(0.0);
    }
}
