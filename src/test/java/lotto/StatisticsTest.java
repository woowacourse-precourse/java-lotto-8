package lotto;

import lotto.model.Rank;
import lotto.model.Statistics;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.*;

class StatisticsTest {

    @DisplayName("총 당첨금과 구입 금액을 기반으로 올바른 수익률을 계산한다.")
    @Test
    void 수익률_계산_정상케이스() {
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);
        result.put(Rank.FIRST, 1);   // 2,000,000,000
        result.put(Rank.SECOND, 0);
        result.put(Rank.THIRD, 1);   // 1,500,000
        result.put(Rank.FOURTH, 1);  // 50,000
        result.put(Rank.FIFTH, 1);   // 5,000

        int purchaseAmount = 5000;  // 로또 5장 (각 1000원)

        Statistics statistics = new Statistics(result, purchaseAmount);
        double profitRate = statistics.calculateProfitRate();

        // (2,000,000,000 + 1,500,000 + 50,000 + 5,000) / 5000 * 100
        double expected = (2_000_000_000 + 1_500_000 + 50_000 + 5_000) / 5000.0 * 100;
        expected = Math.round(expected * 10) / 10.0;

        assertThat(profitRate).isEqualTo(expected);
    }

    @DisplayName("당첨이 하나도 없을 경우 수익률은 0%이다.")
    @Test
    void 수익률_0퍼센트_테스트() {
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);
        result.put(Rank.FIRST, 0);
        result.put(Rank.SECOND, 0);
        result.put(Rank.THIRD, 0);
        result.put(Rank.FOURTH, 0);
        result.put(Rank.FIFTH, 0);

        Statistics statistics = new Statistics(result, 5000);
        assertThat(statistics.calculateProfitRate()).isEqualTo(0.0);
    }

    @DisplayName("소수점 둘째 자리에서 반올림이 올바르게 처리된다.")
    @Test
    void 수익률_반올림_확인() {
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);
        result.put(Rank.FIFTH, 1); // 5,000원

        Statistics statistics = new Statistics(result, 3333);
        double rate = statistics.calculateProfitRate();

        // 5000 / 3333 * 100 = 150.0150 → 150.0으로 반올림되어야 함
        assertThat(rate).isEqualTo(150.0);
    }

    @DisplayName("총 당첨금이 구입금액보다 적으면 수익률이 100% 미만으로 계산된다.")
    @Test
    void 손실_케이스_검증() {
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);
        result.put(Rank.FIFTH, 1); // 5,000원 당첨

        Statistics statistics = new Statistics(result, 10_000);
        double rate = statistics.calculateProfitRate();

        // (5000 / 10000) * 100 = 50.0%
        assertThat(rate).isEqualTo(50.0);
    }
}
