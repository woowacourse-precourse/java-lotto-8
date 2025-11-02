package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import lotto.enums.WinningRank;
import lotto.model.LottoStatistics;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoStatisticsTest {
    @Test
    @DisplayName("로또 당첨 상금과 당첨 개수, 로또 구입 금액을 인자로 받아 수익률을 반환한다.")
    void getLottoReturns() {
        // given
        Long purchase = 8000L;

        // when
        LottoStatistics lottoStatistics = new LottoStatistics(purchase);
        lottoStatistics.record(WinningRank.FIFTH);
        String yield = lottoStatistics.calculateYield();

        // then
        assertThat(yield).isEqualTo("62.5");
    }

    @Test
    @DisplayName("수익률은 소수점 둘째 자리에서 반올림한다.")
    void getLottoReturnsDecimal() {
        // given
        Long purchase = 9000L;

        // when
        LottoStatistics lottoStatistics = new LottoStatistics(purchase);
        lottoStatistics.record(WinningRank.FIFTH);
        String yield = lottoStatistics.calculateYield();

        // then
        assertThat(yield).isEqualTo("55.56");
    }
}
