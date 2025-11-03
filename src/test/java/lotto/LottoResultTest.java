package lotto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {

    private LottoResult lottoResult;

    @BeforeEach
    void setUp() {
        lottoResult = new LottoResult();
    }

    @Test
    void ResultAggregation_Test() {
        lottoResult.addResult(Rank.FIFTH);
        lottoResult.addResult(Rank.THIRD);
        lottoResult.addResult(Rank.ZERO);
        lottoResult.addResult(Rank.ZERO);

        assertThat(lottoResult.getCount(Rank.FIFTH)).isEqualTo(1);
        assertThat(lottoResult.getCount(Rank.THIRD)).isEqualTo(1);
        assertThat(lottoResult.getCount(Rank.ZERO)).isEqualTo(2);

        assertThat(lottoResult.getCount(Rank.FIRST)).isEqualTo(0);
        assertThat(lottoResult.getCount(Rank.SECOND)).isEqualTo(0);
        assertThat(lottoResult.getCount(Rank.FOURTH)).isEqualTo(0);
    }

    @Test
    void RateOfReturn_Example_Test() {
        lottoResult.addResult(Rank.FIFTH);

        double rate = lottoResult.calculateRateOfReturn(8000);

        assertThat(rate).isEqualTo(62.5);
    }

    @Test
    void RateOfReturn_Rounding_Test() {
        lottoResult.addResult(Rank.FIFTH);

        double rate = lottoResult.calculateRateOfReturn(3000);

        assertThat(rate).isEqualTo(166.7);
    }

    @Test
    void RateOfReturn_ZeroPrize_Test() {
        lottoResult.addResult(Rank.ZERO);
        lottoResult.addResult(Rank.ZERO);

        double rate = lottoResult.calculateRateOfReturn(2000);

        assertThat(rate).isEqualTo(0.0);
    }
}