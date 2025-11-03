package lotto;

import java.util.EnumMap;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LottoStatisticsTest {

    @DisplayName("총 수익률을 계산한다.")
    @Test
    void 총_수익률을_계산한다() {
        Map<Rank, Integer> results = new EnumMap<>(Rank.class);
        results.put(Rank.FIFTH, 1);

        LottoStatistics statistics = new LottoStatistics(results);
        int purchaseAmount = 10000;

        double profitRate = statistics.calculateProfitRate(purchaseAmount);

        assertThat(profitRate).isEqualTo(50.0);
    }

    @DisplayName("총 당첨금이 0원일 때 수익률은 0.0이다.")
    @Test
    void 총_당첨금이_0원일_때_수익률은_0이다() {
        Map<Rank, Integer> results = new EnumMap<>(Rank.class);
        results.put(Rank.NONE, 8);

        LottoStatistics statistics = new LottoStatistics(results);
        int purchaseAmount = 10000;

        double profitRate = statistics.calculateProfitRate(purchaseAmount);

        assertThat(profitRate).isEqualTo(0.0);
    }

    @DisplayName("여러 등수가 당첨되었을 때 총 수익률을 계산한다.")
    @Test
    void calculateProfitRateMultipleRanks() {
        Map<Rank, Integer> results = new EnumMap<>(Rank.class);
        results.put(Rank.FIFTH, 2);
        results.put(Rank.FOURTH, 1);

        LottoStatistics statistics = new LottoStatistics(results);
        int purchaseAmount = 10000;

        double profitRate = statistics.calculateProfitRate(purchaseAmount);

        assertThat(profitRate).isEqualTo(600.0);
    }
}
