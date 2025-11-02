package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class ProfitCalculatorTest {

    @DisplayName("모든 등수의 당첨 금액 합계로 수익률을 정확히 계산한다.")
    @Test
    void 수익률_정상계산() {
        Map<LottoRank, Integer> result = new EnumMap<>(LottoRank.class);
        result.put(LottoRank.FIRST, 1);
        result.put(LottoRank.SECOND, 2);
        result.put(LottoRank.FIFTH, 3);

        int purchaseAmount = 10_000;

        double profitRate = ProfitCalculator.calculateProfitRate(result, purchaseAmount);

        long totalReward = (2_000_000_000L * 1) + (30_000_000L * 2) + (5_000L * 3);
        double expected = Math.round(((double) totalReward / purchaseAmount * 100) * 100) / 100.0;

        assertThat(profitRate).isEqualTo(expected);
    }

    @DisplayName("당첨이 하나도 없을 경우 수익률은 0%이다.")
    @Test
    void 당첨없으면_수익률_0() {
        Map<LottoRank, Integer> result = new EnumMap<>(LottoRank.class);
        result.put(LottoRank.NONE, 5);

        int purchaseAmount = 5_000;
        double profitRate = ProfitCalculator.calculateProfitRate(result, purchaseAmount);

        assertThat(profitRate).isEqualTo(0.0);
    }

    @DisplayName("소수점 둘째 자리까지 반올림되어야 한다.")
    @Test
    void 수익률_소수점_둘째자리_반올림() {
        Map<LottoRank, Integer> result = new EnumMap<>(LottoRank.class);
        result.put(LottoRank.FIFTH, 1);

        int purchaseAmount = 8_000;
        double profitRate = ProfitCalculator.calculateProfitRate(result, purchaseAmount);

        assertThat(profitRate).isEqualTo(62.5);
    }

    @DisplayName("모든 등수 개수가 0개일 때도 정상적으로 0%를 반환한다.")
    @Test
    void 모든_등수_0개여도_0퍼센트() {
        Map<LottoRank, Integer> result = new EnumMap<>(LottoRank.class);
        for (LottoRank rank : LottoRank.values()) {
            result.put(rank, 0);
        }

        int purchaseAmount = 10_000;
        double profitRate = ProfitCalculator.calculateProfitRate(result, purchaseAmount);

        assertThat(profitRate).isEqualTo(0.0);
    }

}
