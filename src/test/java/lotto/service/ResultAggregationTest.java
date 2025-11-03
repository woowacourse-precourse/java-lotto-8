package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.*;

class ResultAggregationTest {

    @DisplayName("여러 장의 로또를 등수별로 집계할 수 있다")
    @Test
    void 등수별_집계() {
        // given
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        int bonus = 7;

        List<Lotto> tickets = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),  // FIRST
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),  // SECOND (5 + bonus)
                new Lotto(List.of(1, 2, 3, 4, 9, 10)), // FOURTH (4)
                new Lotto(List.of(1, 2, 3, 10, 11, 12)), // FIFTH (3)
                new Lotto(List.of(8, 9, 10, 11, 12, 13)) // NONE
        );

        // when
        Map<Rank, Integer> counts = ResultAggregator.aggregate(tickets, winning, bonus);

        // then
        assertThat(counts.getOrDefault(Rank.FIRST, 0)).isEqualTo(1);
        assertThat(counts.getOrDefault(Rank.SECOND, 0)).isEqualTo(1);
        assertThat(counts.getOrDefault(Rank.THIRD, 0)).isEqualTo(0);
        assertThat(counts.getOrDefault(Rank.FOURTH, 0)).isEqualTo(1);
        assertThat(counts.getOrDefault(Rank.FIFTH, 0)).isEqualTo(1);
        assertThat(counts.getOrDefault(Rank.NONE, 0)).isEqualTo(1);
    }

    @DisplayName("집계된 결과로 총 상금과 수익률을 계산한다(소수점 둘째 자리에서 반올림)")
    @Test
    void 총상금_및_수익률() {
        // given: 등수별 개수
        Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
        counts.put(Rank.FIRST, 1);   // 2,000,000,000
        counts.put(Rank.SECOND, 1);  //   30,000,000
        counts.put(Rank.FOURTH, 1);  //       50,000
        counts.put(Rank.FIFTH, 1);   //        5,000
        // THIRD/NONE 생략 → 0 으로 간주

        long totalPrize = ProfitCalculator.totalPrize(counts);
        assertThat(totalPrize).isEqualTo(2_030_055_000L);

        int amountSpent = 5 * 1000; // 티켓 5장 구매
        double yield = YieldCalculator.yieldRate(totalPrize, amountSpent);

        // 소수점 한 자리까지 (둘째 자리 반올림)
        assertThat(yield).isEqualTo(40601100.0); // 2,030,055,000 / 5,000 * 100 = 40,601,100.0 %
    }

    @DisplayName("구입금액이 0 이하이면 수익률 계산 시 예외가 발생한다")
    @Test
    void 수익률_분모_검증() {
        assertThatThrownBy(() -> YieldCalculator.yieldRate(1000L, 0))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
