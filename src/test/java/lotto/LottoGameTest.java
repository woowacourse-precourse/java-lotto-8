package lotto;

import lotto.controller.LottoGame;
import lotto.model.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoGameTest {

    @Test
    @DisplayName("구입 금액으로 로또를 생성한다")
    void 구입_금액으로_로또를_생성한다() {
        LottoGame game = new LottoGame();
        
        List<Lotto> lottos = game.purchaseLottos(5000);
        
        assertThat(lottos).hasSize(5);
    }
    
    @Test
    @DisplayName("당첨 번호와 로또들을 비교하여 결과를 계산한다")
    void 당첨_번호와_로또들을_비교하여_결과를_계산한다() {
        LottoGame game = new LottoGame();
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),      // 1등
                new Lotto(List.of(1, 2, 3, 10, 11, 12))    // 5등
        );
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        
        LottoResult result = game.calculateResult(lottos, winningNumbers);
        
        assertThat(result.getStatistics().get(WinningRank.FIRST)).isEqualTo(1);
        assertThat(result.getStatistics().get(WinningRank.FIFTH)).isEqualTo(1);
    }
    
    @Test
    @DisplayName("구입 금액과 당첨 결과로 수익률을 계산한다")
    void 구입_금액과_당첨_결과로_수익률을_계산한다() {
        LottoGame game = new LottoGame();
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12))    // 5등: 5,000원
        );
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        int purchaseAmount = 1000;
        
        double profitRate = game.calculateProfitRate(lottos, winningNumbers, purchaseAmount);
        
        assertThat(profitRate).isEqualTo(500.0);  // (5000 / 1000) * 100 = 500%
    }
}