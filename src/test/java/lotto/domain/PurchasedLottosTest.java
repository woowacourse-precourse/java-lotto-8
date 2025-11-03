package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PurchasedLottosTest {

    @Test
    @DisplayName("구입한 로또 수량과 리스트를 정확히 반환해야 한다")
    void shouldReturnCorrectSizeAndLottosList() {
        // given
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto2 = new Lotto(List.of(7, 8, 9, 10, 11, 12));
        PurchasedLottos purchasedLottos = new PurchasedLottos(List.of(lotto1, lotto2));

        // when
        int size = purchasedLottos.size();
        List<Lotto> lottos = purchasedLottos.getLottos();

        // then
        assertThat(size).isEqualTo(2);
        assertThat(lottos).containsExactly(lotto1, lotto2);
    }

    @Test
    @DisplayName("각 Rank의 당첨 개수를 정확히 계산해야 한다")
    void shouldCalculateCorrectRankCounts_givenWinningLotto() {
        // given
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto2 = new Lotto(List.of(2, 3, 4, 5, 6, 7));
        PurchasedLottos purchasedLottos = new PurchasedLottos(List.of(lotto1, lotto2));

        WinningLotto winningLotto = new WinningLotto(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new LottoNumber(7)
        );

        // when
        LottosStatistic statistic = purchasedLottos.calculateStatistic(winningLotto);

        // then
        assertThat(statistic.getCount(Rank.FIRST)).isEqualTo(1);
        assertThat(statistic.getCount(Rank.SECOND)).isEqualTo(1);
        assertThat(statistic.getCount(Rank.THIRD)).isZero();
        assertThat(statistic.getCount(Rank.FOURTH)).isZero();
        assertThat(statistic.getCount(Rank.FIFTH)).isZero();
        assertThat(statistic.getCount(Rank.NONE)).isZero();
    }
}
