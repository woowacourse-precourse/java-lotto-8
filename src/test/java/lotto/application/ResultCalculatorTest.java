package lotto.application;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.*;

class ResultCalculatorTest {

    @Test
    @DisplayName("보유한 로또들을 순위별로 집계한다")
    void tallyRanks() {
        // 당첨: 1,2,3,4,5,6  / 보너스: 7
        WinningNumbers w = new WinningNumbers(List.of(1,2,3,4,5,6), 7);

        // 각 로또가 만들어내는 순위:
        // FIRST: 6개
        Lotto l1 = new Lotto(List.of(1,2,3,4,5,6));
        // SECOND: 5개 + 보너스
        Lotto l2 = new Lotto(List.of(2,3,4,5,6,7));
        // THIRD: 5개
        Lotto l3 = new Lotto(List.of(1,2,3,4,5,45));
        // FOURTH: 4개
        Lotto l4 = new Lotto(List.of(1,2,3,4,45,44));
        // FIFTH: 3개
        Lotto l5 = new Lotto(List.of(1,2,3,45,44,43));
        // NONE: 0개
        Lotto l6 = new Lotto(List.of(10,20,30,40,41,42));

        List<Lotto> lottos = List.of(l1,l2,l3,l4,l5,l6);

        Map<Rank, Integer> result = ResultCalculator.tallyRanks(lottos, w);

        assertThat(result.getOrDefault(Rank.FIRST, 0)).isEqualTo(1);
        assertThat(result.getOrDefault(Rank.SECOND, 0)).isEqualTo(1);
        assertThat(result.getOrDefault(Rank.THIRD, 0)).isEqualTo(1);
        assertThat(result.getOrDefault(Rank.FOURTH, 0)).isEqualTo(1);
        assertThat(result.getOrDefault(Rank.FIFTH, 0)).isEqualTo(1);
        assertThat(result.getOrDefault(Rank.NONE, 0)).isEqualTo(1);
    }

    @Test
    @DisplayName("집계 결과로 총 상금을 계산한다")
    void totalPrize() {
        Map<Rank, Integer> tally = Map.of(
                Rank.FIRST, 1,      // 2,000,000,000
                Rank.SECOND, 2,     // 60,000,000
                Rank.THIRD, 0,
                Rank.FOURTH, 3,     // 150,000
                Rank.FIFTH, 4       // 20,000
                // NONE은 0원
        );

        long totalPrize = ResultCalculator.totalPrize(tally);
        assertThat(totalPrize).isEqualTo(2_060_170_000L); // 2,000,000,000 + 60,000,000 + 150,000 + 20,000
    }

    @Test
    @DisplayName("총 상금과 구입 금액으로 수익률을 계산하여 X.Y% 형식으로 반환한다(소수 둘째 자리 반올림)")
    void profitRate() {
        long purchaseAmount = 8_000; // 8장 구매
        long totalPrize = 5_000;     // 예: 5등 1개

        String rate = ResultCalculator.profitRate(totalPrize, purchaseAmount);
        assertThat(rate).isEqualTo("62.5%"); // 5000 / 8000 * 100 = 62.5
    }

    @Test
    @DisplayName("집계에 특정 순위가 없더라도 총 상금 계산은 0으로 안전하게 처리한다")
    void absentRanksHandled() {
        Map<Rank, Integer> empty = Map.of();
        long totalPrize = ResultCalculator.totalPrize(empty);
        assertThat(totalPrize).isZero();

        String rate = ResultCalculator.profitRate(0, 8_000);
        assertThat(rate).isEqualTo("0.0%");
    }
}
