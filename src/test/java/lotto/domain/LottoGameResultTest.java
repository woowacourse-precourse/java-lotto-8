package lotto.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottoGameResultTest {

    @Test
    void 등수별로_결과를_집계할_수_있다() {
        Lottos lottos = new Lottos(List.of(
                new Lotto(List.of(1,2,3,4,5,6)), // 1등
                new Lotto(List.of(1,2,3,4,5,7))  // 3등
        ));

        WinningLotto winning = new WinningLotto(List.of(1,2,3,4,5,6), 7);
        LottoGameResult result = LottoGameResult.of(lottos, winning);

        assertThat(result.counts().get(LottoPrize.FIRST)).isEqualTo(1);
        assertThat(result.counts().get(LottoPrize.THIRD)).isEqualTo(1);
    }

    @Test
    void 총_상금을_계산할_수_있다() {
        Lottos lottos = new Lottos(List.of(
                new Lotto(List.of(1,2,3,4,5,6)) // 1등: 2,000,000,000원
        ));

        WinningLotto winning = new WinningLotto(List.of(1,2,3,4,5,6), 7);
        LottoGameResult result = LottoGameResult.of(lottos, winning);

        assertThat(result.totalPrize()).isEqualTo(2_000_000_000L);
    }

    @Test
    void 수익률을_소수점_한자리까지_계산한다() {
        Lottos lottos = new Lottos(List.of(
                new Lotto(List.of(1,2,3,4,5,6))
        ));

        WinningLotto winning = new WinningLotto(List.of(1,2,3,4,5,6), 7);
        LottoGameResult result = LottoGameResult.of(lottos, winning);

        double profitRate = result.profitRate(1000); // 1000원 투자

        assertThat(profitRate).isEqualTo(200000000.0);
    }
}
