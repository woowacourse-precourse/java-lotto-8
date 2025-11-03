package lotto.domain;


import static org.assertj.core.api.Assertions.assertThat;

import java.util.EnumMap;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PrizeCalculatorTest {

    @DisplayName("Rank별 당첨 개수를 Map으로 받아 해당 Rank의 개수를 반환한다")
    @Test
    void Rank별_당첨_개수를_Map으로_받아_해당_Rank의_개수를_반환한다() {
        // Given
        Map<Rank, Integer> matchCountByRank = new EnumMap<>(Rank.class);
        matchCountByRank.put(Rank.FIRST, 1);
        matchCountByRank.put(Rank.SECOND, 2);

        PrizeCalculator calculator = new PrizeCalculator(matchCountByRank);

        // When
        int firstCount = calculator.getCount(Rank.FIRST);
        int secondCount = calculator.getCount(Rank.SECOND);
        int thirdCount = calculator.getCount(Rank.THIRD);

        // Then
        assertThat(firstCount).isEqualTo(1);
        assertThat(secondCount).isEqualTo(2);
        assertThat(thirdCount).isZero();
    }

    @DisplayName("Rank별 당첨 개수를 기반으로 총 상금을 계산한다")
    @Test
    void Rank별_당첨_개수를_기반으로_총_상금을_계산한다() {
        // Given
        Map<Rank, Integer> matchCountByRank = new EnumMap<>(Rank.class);
        matchCountByRank.put(Rank.FIRST, 1);  // 2,000,000,000
        matchCountByRank.put(Rank.FIFTH, 3);  // 5,000 * 3 = 15,000

        PrizeCalculator calculator = new PrizeCalculator(matchCountByRank);

        // When
        Prize totalPrize = calculator.calculateTotalPrize();

        // Then
        assertThat(totalPrize.getAmount()).isEqualTo(2_000_015_000);
    }

    @DisplayName("아무 Rank도 없으면 총 상금은 0원이다")
    @Test
    void 아무_Rank도_없으면_총_상금은_0원이다() {
        // Given
        Map<Rank, Integer> emptyMap = new EnumMap<>(Rank.class);
        PrizeCalculator calculator = new PrizeCalculator(emptyMap);

        // When
        Prize totalPrize = calculator.calculateTotalPrize();

        // Then
        assertThat(totalPrize.getAmount()).isZero();
    }

    @DisplayName("총 상금과 구입 금액을 기반으로 수익률을 계산한다")
    @Test
    void 총_상금과_구입_금액을_기반으로_수익률을_계산한다() {
        // Given
        Map<Rank, Integer> matchCountByRank = new EnumMap<>(Rank.class);
        matchCountByRank.put(Rank.FIFTH, 5); // 5,000 * 5 = 25,000

        PrizeCalculator calculator = new PrizeCalculator(matchCountByRank);
        int puttedAmount = 10_000; // 10,000원어치 구매

        // When
        double profitRate = calculator.calculateProfitRate(puttedAmount);

        // Then
        assertThat(profitRate).isEqualTo(250.0);
    }

    @DisplayName("수익률은 소수점 둘째 자리에서 반올림한다")
    @Test
    void 수익률은_소수점_둘째_자리에서_반올림한다() {
        // Given
        Map<Rank, Integer> matchCountByRank = new EnumMap<>(Rank.class);
        matchCountByRank.put(Rank.FIFTH, 3); // 15,000
        PrizeCalculator calculator = new PrizeCalculator(matchCountByRank);

        // When - 7000 -> 15000원이 된 것으로 약 214.2857. 둘째에서 반올림하면 214.3이 된다.
        double profitRate = calculator.calculateProfitRate(7_000);

        // Then
        assertThat(profitRate).isEqualTo(214.3);
    }
}
