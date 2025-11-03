package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {

    @DisplayName("로또 결과를 올바르게 계산한다.")
    @Test
    void 로또_결과를_올바르게_계산한다() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12)),
                new Lotto(List.of(1, 2, 13, 14, 15, 16))
        );
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winning = new WinningLotto(winningLotto, 7);
        int purchaseAmount = 2000;

        LottoResult result = new LottoResult(lottos, winning, purchaseAmount);

        assertThat(result.getRankCount(LottoRank.FOURTH)).isEqualTo(1);
        assertThat(result.getRankCount(LottoRank.FIFTH)).isEqualTo(1);
    }

    @DisplayName("총 당첨 금액을 올바르게 계산한다.")
    @Test
    void 총_당첨_금액을_올바르게_계산한다() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12)),
                new Lotto(List.of(1, 2, 13, 14, 15, 16))
        );
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winning = new WinningLotto(winningLotto, 7);
        int purchaseAmount = 2000;

        LottoResult result = new LottoResult(lottos, winning, purchaseAmount);

        long totalPrize = result.calculateTotalPrize();
        assertThat(totalPrize).isEqualTo(50_000 + 5_000);
    }

    @DisplayName("수익률을 올바르게 계산한다.")
    @Test
    void 수익률을_올바르게_계산한다() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12)),
                new Lotto(List.of(1, 2, 13, 14, 15, 16))
        );
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winning = new WinningLotto(winningLotto, 7);
        int purchaseAmount = 2000;

        LottoResult result = new LottoResult(lottos, winning, purchaseAmount);

        double profitRate = result.calculateProfitRate();
        assertThat(profitRate).isEqualTo(2750.0); // (55000 / 2000) * 100 = 2750.0
    }

    @DisplayName("당첨이 없으면 수익률이 0%이다.")
    @Test
    void 당첨이_없으면_수익률이_0퍼센트이다() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(10, 11, 12, 13, 14, 15))
        );
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winning = new WinningLotto(winningLotto, 7);
        int purchaseAmount = 1000;

        LottoResult result = new LottoResult(lottos, winning, purchaseAmount);

        double profitRate = result.calculateProfitRate();
        assertThat(profitRate).isEqualTo(0.0);
    }
}

