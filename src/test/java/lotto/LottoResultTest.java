package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {

    @DisplayName("총 당첨 금액을 계산한다")
    @Test
    void 총_당첨_금액() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12)),
                new Lotto(List.of(1, 2, 3, 10, 11, 13))
        );

        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);
        LottoResult result = new LottoResult(lottos, winningLotto);

        assertThat(result.calculateTotalPrize()).isEqualTo(10_000);
    }

    @DisplayName("수익률을 계산한다")
    @Test
    void 수익률_계산() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12))
        );

        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);
        LottoResult result = new LottoResult(lottos, winningLotto);

        assertThat(result.calculateProfitRate(8000)).isEqualTo(62.5);
    }
}