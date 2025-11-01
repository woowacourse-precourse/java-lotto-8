package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {
    @DisplayName("수익률을 정확히 계산한다.")
    @Test
    void 수익률을_정확히_계산한다() {
        LottoResult lottoResult = new LottoResult();
        lottoResult.addRank(Rank.FIFTH);

        double profitRate = lottoResult.calculateProfitRate(8000);

        assertThat(profitRate).isEqualTo(62.5);
    }

    @DisplayName("등수별 당첨 개수를 정확히 집계한다.")
    @Test
    void 등수별_당첨_개수를_정확히_집계한다() {
        LottoResult lottoResult = new LottoResult();
        lottoResult.addRank(Rank.FIFTH);
        lottoResult.addRank(Rank.FIFTH);
        lottoResult.addRank(Rank.FOURTH);

        assertThat(lottoResult.getCount(Rank.FIFTH)).isEqualTo(2);
        assertThat(lottoResult.getCount(Rank.FOURTH)).isEqualTo(1);
        assertThat(lottoResult.getCount(Rank.THIRD)).isEqualTo(0);
    }

    @DisplayName("당첨되지 않은 경우는 집계하지 않는다.")
    @Test
    void 당첨되지_않은_경우는_집계하지_않는다() {
        LottoResult lottoResult = new LottoResult();
        lottoResult.addRank(Rank.NONE);

        assertThat(lottoResult.getCount(Rank.NONE)).isEqualTo(0);
    }
}





