package lotto.domain.service;

import lotto.domain.draw.Rank;
import lotto.domain.draw.WinningLotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class WinningLottoAndResultTest {

    @Test
    @DisplayName("로또가 6개 일치하면 1등")
    void matchFirstRank() {
        WinningLotto winning = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Rank rank = winning.match(List.of(1, 2, 3, 4, 5, 6));
        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @Test
    @DisplayName("로또가 5개 + 보너스 번호 일치하면 2등")
    void matchSecondRank() {
        WinningLotto winning = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Rank rank = winning.match(List.of(1, 2, 3, 4, 5, 7));
        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @Test
    @DisplayName("LottoResult에서 수익률이 정확히 계산된다")
    void profitRate() {
        List<Rank> ranks = List.of(Rank.FIFTH, Rank.FIRST, Rank.NONE);
        LottoResult result = new LottoResult(ranks);
        double rate = result.calculateProfitRate(3000);
        assertThat(rate).isCloseTo(6.667E7, withinPercentage(0.01));
    }
}
