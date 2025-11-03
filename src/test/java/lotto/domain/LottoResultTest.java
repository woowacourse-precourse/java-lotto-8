package lotto.domain;

import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {

    @DisplayName("구매한 로또들과 당첨 번호를 바탕으로 올바른 당첨 통계를 생성한다.")
    @Test
    void calculateStatistics() {
        // given
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 10, 11, 12)); // 5등
        Lotto lotto2 = new Lotto(List.of(1, 2, 3, 4, 11, 12)); // 4등
        Lotto lotto3 = new Lotto(List.of(8, 9, 10, 11, 12, 13)); // 꽝
        List<Lotto> purchasedLottos = List.of(lotto1, lotto2, lotto3);

        WinningLotto winningLotto = new WinningLotto("1,2,3,4,5,6", "7");

        // when
        LottoResult result = new LottoResult(purchasedLottos, winningLotto);
        Map<Rank, Integer> statistics = result.getStatistics();

        // then
        assertThat(statistics.getOrDefault(Rank.FIFTH, 0)).isEqualTo(1);
        assertThat(statistics.getOrDefault(Rank.FOURTH, 0)).isEqualTo(1);
        assertThat(statistics.getOrDefault(Rank.MISS, 0)).isEqualTo(1);
        assertThat(statistics.getOrDefault(Rank.THIRD, 0)).isEqualTo(0);
    }
}
