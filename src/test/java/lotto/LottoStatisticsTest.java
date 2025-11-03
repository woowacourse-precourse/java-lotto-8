package lotto;

import lotto.domain.Lotto;
import lotto.domain.LottoStatistics;
import lotto.domain.WinningLotto;
import lotto.domain.WinningResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoStatisticsTest {

    @DisplayName("로또 리스트와 당첨 정보를 기반으로 등수별 개수가 올바르게 집계된다.")
    @Test
    void 등수별_통계_집계() {
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);

        Lotto threeMatch = new Lotto(List.of(1, 2, 3, 10, 11, 12));
        Lotto fourMatch = new Lotto(List.of(1, 2, 3, 4, 10, 11));
        Lotto fiveMatch = new Lotto(List.of(1, 2, 3, 4, 5, 10));
        Lotto fiveBonusMatch = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        Lotto sixMatch = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto miss = new Lotto(List.of(10, 11, 12, 13, 14, 15));

        List<Lotto> lottos = List.of(
                threeMatch,
                fourMatch,
                fiveMatch,
                fiveBonusMatch,
                sixMatch,
                miss
        );

        LottoStatistics statistics = new LottoStatistics(lottos, winningLotto);

        assertThat(statistics.getCount(WinningResult.THREE)).isEqualTo(1);
        assertThat(statistics.getCount(WinningResult.FOUR)).isEqualTo(1);
        assertThat(statistics.getCount(WinningResult.FIVE)).isEqualTo(1);
        assertThat(statistics.getCount(WinningResult.FIVE_BONUS)).isEqualTo(1);
        assertThat(statistics.getCount(WinningResult.SIX)).isEqualTo(1);
        // MISS는 집계 대상이 아니므로 항상 0
        assertThat(statistics.getCount(WinningResult.MISS)).isZero();
    }
}