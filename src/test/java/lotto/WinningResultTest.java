package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class WinningResultTest {
    @Test
    void 당첨_결과를_계산한다() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),
                new Lotto(List.of(1, 2, 3, 8, 9, 10))
        );

        WinningResult result = new WinningResult(lottos, winningLotto, bonusNumber);
        Map<WinningRank, Integer> rankCount = result.getRankCount();

        assertThat(rankCount.get(WinningRank.FIRST)).isEqualTo(1);
        assertThat(rankCount.get(WinningRank.SECOND)).isEqualTo(1);
        assertThat(rankCount.get(WinningRank.FIFTH)).isEqualTo(1);
    }

    @Test
    void 총_당첨_금액을_계산한다() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(1, 2, 3, 8, 9, 10))
        );

        WinningResult result = new WinningResult(lottos, winningLotto, bonusNumber);
        int totalPrize = result.calculateTotalPrize();

        assertThat(totalPrize).isEqualTo(2_000_000_000 + 5_000);
    }

    @Test
    void 당첨되지_않은_로또도_정확히_계산한다() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;
        List<Lotto> lottos = List.of(
                new Lotto(List.of(10, 11, 12, 13, 14, 15))
        );

        WinningResult result = new WinningResult(lottos, winningLotto, bonusNumber);
        Map<WinningRank, Integer> rankCount = result.getRankCount();

        assertThat(rankCount.get(WinningRank.NONE)).isEqualTo(1);
    }
}

