package lotto.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.EnumMap;
import java.util.Map;
import lotto.model.RankType;
import org.junit.jupiter.api.Test;

class ProfitCalculatorTest {

    @Test
    void 수익률_계산_테스트() {
        Map<RankType, Integer> result = new EnumMap<>(RankType.class);
        result.put(RankType.FIFTH, 1);  // 5,000
        result.put(RankType.FOURTH, 0);
        result.put(RankType.THIRD, 0);
        result.put(RankType.SECOND, 0);
        result.put(RankType.FIRST, 0);

        // 구입 금액 8,000원 → 5,000 / 8,000 * 100 = 62.5%
        double rate = ProfitCalculator.calculateProfitRate(result, 8000);
        assertThat(rate).isEqualTo(62.5);
    }

    @Test
    void 수익_없으면_0퍼_테스트() {
        Map<RankType, Integer> result = new EnumMap<>(RankType.class);
        double rate = ProfitCalculator.calculateProfitRate(result, 10000);
        assertThat(rate).isEqualTo(0.0);
    }
}
