package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.domain.WinningNumbers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottosTest {

    @Test
    @DisplayName("로또 리스트의 개수를 반환한다.")
    void getCount() {
        List<Lotto> lottoList = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(7, 8, 9, 10, 11, 12))
        );
        Lottos lottos = new Lottos(lottoList);

        assertThat(lottos.getCount()).isEqualTo(2);
    }

    @Test
    @DisplayName("당첨 결과를 계산한다.")
    void calculateResult() {
        List<Lotto> lottoList = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(1, 2, 3, 4, 5, 7))
        );
        Lottos lottos = new Lottos(lottoList);
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);

        LottoResult result = lottos.calculateResult(winningNumbers);

        assertThat(result.getCountByRank(LottoRank.FIRST)).isEqualTo(1);
        assertThat(result.getCountByRank(LottoRank.SECOND)).isEqualTo(1);
    }
}
