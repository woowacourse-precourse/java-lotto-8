package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.EnumMap;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LottoResultTest {

    private Map<Rank, Integer> statistics;
    private LottoResult lottoResult;

    @BeforeEach
    void setUp() {
        // 5등 1개, 4등 1개 당첨 (총 55,000원)
        statistics = new EnumMap<>(Rank.class);
        statistics.put(Rank.FIFTH, 1);
        statistics.put(Rank.FOURTH, 1);
        statistics.put(Rank.MISS, 12); // 꽝 12개

        lottoResult = new LottoResult(statistics);
    }

    @Test
    @DisplayName("총 당첨금을 정확히 계산한다")
    void getTotalPrize_ShouldReturnCorrectSum() {
        // given
        long expectedPrize = Rank.FIFTH.getPrizeMoney() + Rank.FOURTH.getPrizeMoney(); // 5,000 + 50,000

        // when
        long totalPrize = lottoResult.getTotalPrize();

        // then
        assertThat(totalPrize).isEqualTo(expectedPrize);
    }

    @ParameterizedTest
    @CsvSource({
            "80000, 68.8",
            "55000, 100.0",
            "110000, 50.0",
            "1000, 0.0"
    })
    @DisplayName("총 수익률을 소수점 둘째 자리에서 반올림하여 계산한다")
    void calculateProfitRate_ShouldReturnCorrectRate(long purchaseAmount, double expectedRate) {
        // given
        // 0원 당첨 케이스를 위한 별도 LottoResult
        if (purchaseAmount == 1000) {
            Map<Rank, Integer> noWinStats = Map.of(Rank.MISS, 1);
            lottoResult = new LottoResult(noWinStats);
        }

        // when
        double profitRate = lottoResult.calculateProfitRate(purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(expectedRate);
    }

    @Test
    @DisplayName("특정 등수의 당첨 개수를 정확히 반환한다")
    void getRankCount_ShouldReturnCorrectCount() {
        // when
        int fifthCount = lottoResult.getRankCount(Rank.FIFTH);
        int fourthCount = lottoResult.getRankCount(Rank.FOURTH);
        int firstCount = lottoResult.getRankCount(Rank.FIRST); // 0개

        // then
        assertThat(fifthCount).isEqualTo(1);
        assertThat(fourthCount).isEqualTo(1);
        assertThat(firstCount).isEqualTo(0);
    }
}
