package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.LottoRank;
import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.domain.WinningLotto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoServiceTest {

    private LottoService lottoService;

    @BeforeEach
    void setUp() {
        LottoMachine lottoMachine = new LottoMachine();
        lottoService = new LottoService(lottoMachine);
    }

    @DisplayName("buyLottos()가 구입 금액만큼 로또를 정확히 발행하는지 확인한다.")
    @Test
    void buyLottosTest() {
        // given
        int purchaseAmount = 8000;

        // when
        Lottos lottos = lottoService.buyLottos(purchaseAmount);

        // then
        assertThat(lottos.getIssuedLottos()).hasSize(8);
    }

    @DisplayName("calculateWinningResult()가 당첨 통계를 정확히 계산하는지 확인한다.")
    @Test
    void calculateWinningResultTest() {
        // given
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7);

        Lottos userLottos = new Lottos(List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12)),
                new Lotto(List.of(1, 2, 3, 4, 10, 11)),
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(10, 11, 12, 13, 14, 15)),
                new Lotto(List.of(10, 11, 12, 13, 14, 15))
        ));

        // when
        LottoResult result = lottoService.calculateWinningResult(userLottos, winningLotto);
        Map<LottoRank, Integer> statistics = result.getStatistics();

        // then
        assertThat(statistics.get(LottoRank.FIRST)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.SECOND)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.THIRD)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.FOURTH)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.FIFTH)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.MISS)).isEqualTo(2);
    }
}