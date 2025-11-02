package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {
    @DisplayName("당첨 결과를 추가하고 조회할 수 있다.")
    @Test
    void 당첨_결과_추가() {
        LottoResult result = new LottoResult();
        result.addRank(Rank.FIFTH);
        result.addRank(Rank.FIFTH);
        result.addRank(Rank.FOURTH);

        assertThat(result.getResultMap().get(Rank.FIFTH)).isEqualTo(2);
        assertThat(result.getResultMap().get(Rank.FOURTH)).isEqualTo(1);
    }

    @DisplayName("총 당첨 금액을 계산한다.")
    @Test
    void 총_당첨_금액_계산() {
        LottoResult result = new LottoResult();
        result.addRank(Rank.FIFTH); // 5,000원
        result.addRank(Rank.FOURTH); // 50,000원

        assertThat(result.calculateTotalPrizeMoney()).isEqualTo(55_000);
    }

    @DisplayName("수익률을 올바르게 계산한다.")
    @Test
    void 수익률_계산() {
        LottoResult result = new LottoResult();
        result.addRank(Rank.FIFTH); // 5,000원

        double profitRate = result.calculateProfitRate(8000);

        assertThat(profitRate).isEqualTo(62.5);
    }

    @DisplayName("수익률이 소수점 둘째 자리에서 반올림된다.")
    @Test
    void 수익률_반올림() {
        LottoResult result = new LottoResult();
        result.addRank(Rank.FIFTH); // 5,000원

        double profitRate = result.calculateProfitRate(9000);

        assertThat(profitRate).isEqualTo(55.6); // 55.555... -> 55.6
    }

    @DisplayName("당첨되지 않은 경우 0이 집계된다.")
    @Test
    void 낙첨_결과() {
        LottoResult result = new LottoResult();
        result.addRank(Rank.NONE);

        assertThat(result.calculateTotalPrizeMoney()).isEqualTo(0);
    }
}
