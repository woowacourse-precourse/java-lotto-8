package lotto.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {

    private LottoResult lottoResult;

    @BeforeEach
    void setUp() {
        lottoResult = new LottoResult();
    }

    @DisplayName("LottoResult가 정상적으로 초기화되었는지 확인한다.")
    @Test
    void initializeResult() {
        // when
        Map<LottoRank, Integer> statistics = lottoResult.getStatistics();

        // then
        assertThat(statistics.get(LottoRank.FIRST)).isZero();
        assertThat(statistics.get(LottoRank.SECOND)).isZero();
        assertThat(statistics.get(LottoRank.THIRD)).isZero();
        assertThat(statistics.get(LottoRank.FOURTH)).isZero();
        assertThat(statistics.get(LottoRank.FIFTH)).isZero();
        assertThat(statistics.get(LottoRank.MISS)).isZero();
    }

    @DisplayName("add() 호출 시 당첨 등급 통계가 정확히 누적된다.")
    @Test
    void addRankStatistics() {
        // given
        lottoResult.add(LottoRank.FIFTH);
        lottoResult.add(LottoRank.FIFTH);
        lottoResult.add(LottoRank.FOURTH);
        lottoResult.add(LottoRank.MISS);

        // when
        Map<LottoRank, Integer> statistics = lottoResult.getStatistics();

        // then
        assertThat(statistics.get(LottoRank.FIFTH)).isEqualTo(2);
        assertThat(statistics.get(LottoRank.FOURTH)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.MISS)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.FIRST)).isZero();
    }

    @DisplayName("총 수익률을 요구사항(소수점 둘째 자리 반올림)에 맞게 정확히 계산한다.")
    @ParameterizedTest
    @CsvSource({
            "8000, 5000, 62.5",   // 8000원 투자, 5000원(5등 1개) 당첨
            "1000, 5000, 500.0",  // 1000원 투자, 5000원(5등 1개) 당첨
            "14000, 5000, 35.7",  // 14000원 투자, 5000원(5등 1개) 당첨 (35.714... -> 35.7)
            "7000, 0, 0.0",       // 7000원 투자, 0원 당첨
            "3000, 10000, 333.3"  // 3000원 투자, 10000원(5등 2개) 당첨 (333.333... -> 333.3)
    })
    void calculateProfitRate(int purchaseAmount, long totalPrizeRank, double expectedRate) {
        // given
        int count = (int) (totalPrizeRank / 5000);
        for(int i=0; i < count; i++) {
            lottoResult.add(LottoRank.FIFTH);
        }

        // when
        String profitRateString = lottoResult.calculateProfitRate(purchaseAmount);

        // then
        assertThat(profitRateString).isEqualTo(Double.toString(expectedRate));
    }

    @DisplayName("수익률 계산 시 쉼표 포맷팅을 확인한다.")
    @Test
    void calculateProfitRateWithFormatting() {
        // given
        lottoResult.add(LottoRank.THIRD);
        lottoResult.add(LottoRank.THIRD);

        // when
        String profitRateString = lottoResult.calculateProfitRate(1000);

        // then
        assertThat(profitRateString).isEqualTo("300,000.0");
    }
}