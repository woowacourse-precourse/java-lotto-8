package lotto.domain.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.Map;

import lotto.domain.model.Money;
import lotto.domain.model.Rank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class StatisticsTest {

    private Map<Rank, Integer> countsOf(int first, int second, int third, int fourth, int fifth, int miss) {
        EnumMap<Rank, Integer> map = new EnumMap<>(Rank.class);
        map.put(Rank.FIRST, first);
        map.put(Rank.SECOND, second);
        map.put(Rank.THIRD, third);
        map.put(Rank.FOURTH, fourth);
        map.put(Rank.FIFTH, fifth);
        map.put(Rank.MISS, miss);
        return map;
    }

    @Nested
    @DisplayName("총 상금 계산")
    class TotalPrize {

        @Test
        @DisplayName("등수별 개수를 상금 테이블에 곱하여 합산한다")
        void sum_all_prizes() {
            // FIRST~MISS 각 1개씩
            Map<Rank, Integer> counts = countsOf(1, 1, 1, 1, 1, 1);

            Statistics stats = Statistics.of(counts, Money.of(1_000)); // 구매금액은 합산과 무관

            long expected =
                    Rank.FIRST.prize() +
                            Rank.SECOND.prize() +
                            Rank.THIRD.prize() +
                            Rank.FOURTH.prize() +
                            Rank.FIFTH.prize() +
                            Rank.MISS.prize();
            assertThat(stats.totalPrize()).isEqualTo(expected); // 2,031,555,000
        }
    }

    @Nested
    @DisplayName("수익률(%) 계산 - 소수 첫째 자리까지, 둘째 자리에서 HALF_UP")
    class YieldPercent {

        @Test
        @DisplayName("예시: 8,000원 구매에 5,000원 당첨 → 62.5%")
        void example_625() {
            Map<Rank, Integer> counts = countsOf(0, 0, 0, 0, 1, 0); // FIFTH 1개 = 5,000원
            Money purchase = Money.of(8_000);

            Statistics stats = Statistics.of(counts, purchase);

            assertThat(stats.yieldPercent())         // BigDecimal(scale=1)
                    .isEqualByComparingTo(new BigDecimal("62.5"));
        }

        @Test
        @DisplayName("큰 상금/작은 구매금액에서도 정확히 계산되고 스케일=1 유지")
        void large_ratio_scale_is_one() {
            Map<Rank, Integer> counts = countsOf(1, 0, 0, 0, 0, 0); // FIRST 1개 = 2,000,000,000
            Money purchase = Money.of(1_000); // 1장

            Statistics stats = Statistics.of(counts, purchase);

            BigDecimal expected = BigDecimal
                    .valueOf(Rank.FIRST.prize())
                    .multiply(BigDecimal.valueOf(100))
                    .divide(BigDecimal.valueOf(purchase.value()), 1, RoundingMode.HALF_UP);

            assertThat(stats.yieldPercent()).isEqualByComparingTo(expected);
            assertThat(stats.yieldPercent().scale()).isEqualTo(1);
        }

        @Test
        @DisplayName("전부 낙첨(0원) → 0.0%")
        void zero_winning() {
            Map<Rank, Integer> counts = countsOf(0, 0, 0, 0, 0, 5);
            Money purchase = Money.of(5_000);

            Statistics stats = Statistics.of(counts, purchase);

            assertThat(stats.yieldPercent()).isEqualByComparingTo(new BigDecimal("0.0"));
        }
    }
}
