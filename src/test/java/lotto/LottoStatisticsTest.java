package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashMap;
import java.util.Map;
import lotto.enums.WinningRank;
import lotto.model.LottoStatistics;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoStatisticsTest {
    @Test
    @DisplayName("로또 당첨 상금과 당첨 개수, 로또 구입 금액을 인자로 받아 수익률을 반환한다.")
    void getLottoReturns() {
        // given
        Map<WinningRank, Long> winningCount = new HashMap<>();
        winningCount.put(WinningRank.FIRST, 0L);
        winningCount.put(WinningRank.SECOND, 0L);
        winningCount.put(WinningRank.THIRD, 0L);
        winningCount.put(WinningRank.FOURTH, 0L);
        winningCount.put(WinningRank.FIFTH, 1L);

        Long purchase = 8000L;

        // when
        LottoStatistics lottoStatistics = new LottoStatistics(winningCount);
        String yield = lottoStatistics.calculateYield(purchase);

        // then
        assertThat(yield).isEqualTo("62.5");
    }

    @Test
    @DisplayName("수익률은 소수점 둘째 자리에서 반올림한다.")
    void getLottoReturnsDecimal() {
        // given
        Map<WinningRank, Long> winningCount = new HashMap<>();
        winningCount.put(WinningRank.FIRST, 0L);
        winningCount.put(WinningRank.SECOND, 0L);
        winningCount.put(WinningRank.THIRD, 0L);
        winningCount.put(WinningRank.FOURTH, 0L);
        winningCount.put(WinningRank.FIFTH, 1L);

        Long purchase = 9000L;

        // when
        LottoStatistics lottoStatistics = new LottoStatistics(winningCount);
        String yield = lottoStatistics.calculateYield(purchase);

        // then
        assertThat(yield).isEqualTo("55.56");
    }
}
