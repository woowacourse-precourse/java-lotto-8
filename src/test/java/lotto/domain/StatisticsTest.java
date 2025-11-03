package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class StatisticsTest {

    @DisplayName("당첨 통계와 구입 금액으로 총수익률(62.5%)을 정확히 계산한다.")
    @Test
    void 수익률_계산_테스트_1() {
        // given
        // 5등(5,000원) 1개, 나머지는 0개
        Map<Rank, Integer> results = new EnumMap<>(Rank.class);
        results.put(Rank.FIRST, 0);
        results.put(Rank.SECOND, 0);
        results.put(Rank.THIRD, 0);
        results.put(Rank.FOURTH, 0);
        results.put(Rank.FIFTH, 1);
        results.put(Rank.MISS, 7); // 낙첨 7개 (수익률 계산에 영향 X)

        Statistics statistics = new Statistics(results);
        int purchaseAmount = 8000; // 8,000원 구매

        // when
        // 5000 / 8000 * 100 = 62.5
        double profitRate = statistics.calculateProfitRate(purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(62.5);
    }

    @DisplayName("당첨 통계와 구입 금액으로 총수익률(51.5%)을 정확히 계산한다.")
    @Test
    void 수익률_계산_테스트_2() {
        // given
        // 5등(5,000원) 1개, 4등(50,000원) 1개
        Map<Rank, Integer> results = new EnumMap<>(Rank.class);
        results.put(Rank.FIRST, 0);
        results.put(Rank.SECOND, 0);
        results.put(Rank.THIRD, 0);
        results.put(Rank.FOURTH, 1); // 50,000원
        results.put(Rank.FIFTH, 1);  // 5,000원
        results.put(Rank.MISS, 98);

        Statistics statistics = new Statistics(results);
        int purchaseAmount = 106796;

        // when
        // (50000 + 5000) / 106796 * 100 = 51.500...
        double profitRate = statistics.calculateProfitRate(purchaseAmount);

        // then
        // 소수점 둘째 자리에서 반올림 -> 51.5
        assertThat(profitRate).isEqualTo(51.5);
    }
}