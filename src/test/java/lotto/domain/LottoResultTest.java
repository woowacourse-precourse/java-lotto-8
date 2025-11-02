package lotto.domain;

import java.util.EnumMap;
import java.util.Map;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoResultTest {

    @Test
    @DisplayName("5등 1개 당첨 시, 8000원 구매 금액 대비 수익률 62.5%를 반환한다")
    void shouldCalculateProfitRateForOneFifthPlaceWin() {
        PurchaseAmount purchaseAmount = new PurchaseAmount("8000");
        Map<LottoRank, Integer> rankCounts = new EnumMap<>(LottoRank.class);
        for (LottoRank rank : LottoRank.values()) {
            rankCounts.put(rank, 0);
        }
        rankCounts.put(LottoRank.FIFTH, 1); // 5등만 1개로 설정
        LottoResult lottoResult = new LottoResult(rankCounts);

        // (5,000 / 8,000) * 100 = 62.5
        Assertions.assertThat(lottoResult.calculateProfitRate(purchaseAmount)).isEqualTo(62.5);
    }

    @Test
    @DisplayName("4등 1개, 5등 1개 당첨 시, 2000원 구매 금액 대비 수익률 2750.0%를 반환한다")
    void shouldCalculateProfitRateForMultipleWins() {
        PurchaseAmount purchaseAmount = new PurchaseAmount("2000");
        Map<LottoRank, Integer> rankCounts = new EnumMap<>(LottoRank.class);
        for (LottoRank rank : LottoRank.values()) {
            rankCounts.put(rank, 0);
        }
        rankCounts.put(LottoRank.FOURTH, 1);
        rankCounts.put(LottoRank.FIFTH, 1);
        LottoResult lottoResult = new LottoResult(rankCounts);

        // (55,000 / 2,000) * 100 = 27.5 * 100 = 2750.0
        Assertions.assertThat(lottoResult.calculateProfitRate(purchaseAmount)).isEqualTo(2750.0);
    }
}
