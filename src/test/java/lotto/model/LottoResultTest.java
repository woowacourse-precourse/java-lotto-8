package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class LottoResultTest {

    @Test
    void addRankAndGetCount() {
        LottoResult result = new LottoResult();

        result.addRank(Rank.FIFTH);
        result.addRank(Rank.FIFTH);
        result.addRank(Rank.FOURTH);

        assertThat(result.getCount(Rank.FIFTH)).isEqualTo(2);
        assertThat(result.getCount(Rank.FOURTH)).isEqualTo(1);
        assertThat(result.getCount(Rank.THIRD)).isEqualTo(0);
    }

    @Test
    void addRankNone() {
        LottoResult result = new LottoResult();
        result.addRank(Rank.NONE);

        assertThat(result.getCount(Rank.NONE)).isEqualTo(0);
    }

    @Test
    void calculateProfitRate() {
        LottoResult result = new LottoResult();
        result.addRank(Rank.FIFTH); // 5,000원

        double profitRate = result.calculateProfitRate(8000);
        assertThat(profitRate).isEqualTo(62.5);
    }

    @Test
    void calculateProfitRateWithNoWin() {
        LottoResult result = new LottoResult();

        double profitRate = result.calculateProfitRate(5000);
        assertThat(profitRate).isEqualTo(0.0);
    }

    @Test
    void calculateProfitRateWithMultipleRanks() {
        LottoResult result = new LottoResult();
        result.addRank(Rank.FIFTH);  // 5,000원
        result.addRank(Rank.FOURTH); // 50,000원
        // 총 55,000원

        double profitRate = result.calculateProfitRate(10000);
        assertThat(profitRate).isEqualTo(550.0);
    }
}
