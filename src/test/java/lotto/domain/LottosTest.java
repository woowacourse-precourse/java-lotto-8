package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottosTest {

    @DisplayName("로또 목록으로 Lottos를 생성한다")
    @Test
    void createLottos() {
        List<Lotto> lottoList = List.of(
            Lotto.from(List.of(1, 2, 3, 4, 5, 6)),
            Lotto.from(List.of(7, 8, 9, 10, 11, 12))
        );

        Lottos lottos = Lottos.from(lottoList);

        assertThat(lottos.size()).isEqualTo(2);
    }

    @DisplayName("구입 금액으로 로또 구매 개수를 계산한다")
    @Test
    void calculateLottoCount() {
        int purchaseAmount = 5000;

        int count = Lottos.calculateLottoCount(purchaseAmount);

        assertThat(count).isEqualTo(5);
    }

    @DisplayName("구매한 로또 목록을 반환한다")
    @Test
    void getLottos() {
        List<Lotto> lottoList = List.of(
            Lotto.from(List.of(1, 2, 3, 4, 5, 6)),
            Lotto.from(List.of(7, 8, 9, 10, 11, 12))
        );
        Lottos lottos = Lottos.from(lottoList);

        List<Lotto> result = lottos.getLottos();

        assertThat(result).hasSize(2);
    }

    @DisplayName("당첨 통계를 계산한다")
    @Test
    void calculateWinningStatistics() {
        List<Lotto> lottoList = List.of(
            Lotto.from(List.of(1, 2, 3, 4, 5, 6)),  // 1등
            Lotto.from(List.of(1, 2, 3, 4, 5, 7)),  // 2등
            Lotto.from(List.of(1, 2, 3, 8, 9, 10))  // 5등
        );
        Lottos lottos = Lottos.from(lottoList);
        LottoWinningNumbers winningNumbers = LottoWinningNumbers.of(List.of(1, 2, 3, 4, 5, 6), 7);

        LottoWinningStatistics statistics = lottos.calculateWinningStatistics(winningNumbers);

        assertThat(statistics.getStatistics().get(Rank.FIRST)).isEqualTo(1);
        assertThat(statistics.getStatistics().get(Rank.SECOND)).isEqualTo(1);
        assertThat(statistics.getStatistics().get(Rank.FIFTH)).isEqualTo(1);
    }
}