package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {

    @DisplayName("당첨 등수를 추가할 수 있다.")
    @Test
    void 당첨_등수를_추가할_수_있다() {
        LottoResult result = new LottoResult();

        result.addRank(Rank.FIRST);
        result.addRank(Rank.FIFTH);
        result.addRank(Rank.FIFTH);

        assertThat(result.getCountByRank(Rank.FIRST)).isEqualTo(1);
        assertThat(result.getCountByRank(Rank.FIFTH)).isEqualTo(2);
    }

    @DisplayName("수익률을 계산한다.")
    @Test
    void 수익률을_계산한다() {
        LottoResult result = new LottoResult();
        result.addRank(Rank.FIFTH);

        double profitRate = result.calculateProfitRate(8000);

        assertThat(profitRate).isEqualTo(62.5);
    }

    @DisplayName("당첨 내역이 없으면 수익률은 0이다.")
    @Test
    void 당첨_내역이_없으면_수익률은_0이다() {
        LottoResult result = new LottoResult();

        double profitRate = result.calculateProfitRate(8000);

        assertThat(profitRate).isEqualTo(0.0);
    }
}