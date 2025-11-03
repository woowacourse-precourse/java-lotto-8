package lotto.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.*;

class ProfitTest {

    private Map<LottoRank, Integer> countsOf(Object[][] pairs) {
        Map<LottoRank, Integer> m = new EnumMap<>(LottoRank.class);
        for (Object[] p : pairs) {
            LottoRank r = (LottoRank) p[0];
            int c = (int) p[1];
            m.put(r, c);
        }
        return m;
    }

    @Test
    @DisplayName("총 상금 계산 정확성")
    void totalPrizeCalculation() {
        Map<LottoRank, Integer> counts = countsOf(new Object[][]{
                {LottoRank.FIRST, 1},
                {LottoRank.SECOND, 1},
                {LottoRank.THIRD, 1}
        });
        Profit profit = Profit.of(counts, 10_000);

        long expected = (long) LottoRank.FIRST.getPrize()
                + LottoRank.SECOND.getPrize()
                + LottoRank.THIRD.getPrize();
        assertThat(profit.totalPrize()).isEqualTo(expected);
    }

    @Test
    @DisplayName("수익률 계산 정확성 (예: 5만원/8만원 → 62.5%)")
    void ratePercentCalculation() {
        Map<LottoRank, Integer> counts = countsOf(new Object[][]{
                {LottoRank.FOURTH, 1} // 50,000원
        });
        Profit profit = Profit.of(counts, 80_000);
        assertThat(profit.ratePercent()).isEqualTo(62.5);
    }

    @Test
    @DisplayName("지출 0일 때 방어로직: 0.0%")
    void ratePercentWithZeroSpent() {
        Map<LottoRank, Integer> counts = countsOf(new Object[][]{
                {LottoRank.FIRST, 1}
        });
        Profit profit = Profit.of(counts, 0);
        assertThat(profit.ratePercent()).isEqualTo(0.0);
    }

    @Test
    @DisplayName("정확한 반올림 검증 (30,000,000 / 45,000,000 → 66.7%)")
    void roundingTest() {
        Map<LottoRank, Integer> counts = countsOf(new Object[][]{
                {LottoRank.SECOND, 1} // 30,000,000원
        });
        Profit profit = Profit.of(counts, 45_000_000);
        assertThat(profit.ratePercent()).isEqualTo(66.7);
    }

    @Test
    @DisplayName("불변성: 외부 맵 변경이 Profit에 영향 주지 않음")
    void immutabilityTest() {
        Map<LottoRank, Integer> counts = new EnumMap<>(LottoRank.class);
        counts.put(LottoRank.SECOND, 1); // 30,000,000
        Profit profit = Profit.of(counts, 90_000_000);
        long before = profit.totalPrize();

        // 외부에서 맵을 변경
        counts.put(LottoRank.FIRST, 1); // 2,000,000,000 추가 시도

        // Profit은 이미 합산된 값을 보존해야 한다
        assertThat(profit.totalPrize()).isEqualTo(before);
        assertThat(profit.spent()).isEqualTo(90_000_000);
    }
}
