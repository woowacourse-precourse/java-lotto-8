package lotto.domain;

import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {

    @DisplayName("당첨 통계를 정확히 계산한다.")
    @Test
    void calculateStatisticsTest() {
        // 5등 1개 (3개 일치)
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 10, 11, 12));
        // 꽝 1개 (2개 일치)
        Lotto lotto2 = new Lotto(List.of(1, 2, 13, 14, 15, 16));

        List<Lotto> purchasedLottos = List.of(lotto1, lotto2);
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        LottoResult lottoResult = new LottoResult(purchasedLottos, winningNumbers, bonusNumber);
        Map<LottoRank, Integer> statistics = lottoResult.getStatistics();

        assertThat(statistics.get(LottoRank.FIFTH)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.MISS)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.FIRST)).isEqualTo(0);
    }

    @DisplayName("총 수익률을 소수점 둘째 자리에서 반올림하여 계산한다.")
    @Test
    void calculateProfitRateTest() {
        // 5등 1개 (5,000원)
        Lotto lotto = new Lotto(List.of(1, 2, 3, 10, 11, 12));
        List<Lotto> purchasedLottos = List.of(lotto);
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        // 총 구입 금액: 8,000원
        int purchaseAmount = 8000;

        LottoResult lottoResult = new LottoResult(purchasedLottos, winningNumbers, bonusNumber);
        // (5,000 / 8,000) * 100 = 62.5
        double profitRate = lottoResult.calculateProfitRate(purchaseAmount);

        assertThat(profitRate).isEqualTo(62.5);
    }
}