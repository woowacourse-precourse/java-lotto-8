package lotto;

import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.service.LottoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoServiceTest {

    private LottoService lottoService;
    private WinningLotto winningLotto;

    @BeforeEach
    void setUp() {
        lottoService = new LottoService();
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;
        winningLotto = new WinningLotto(winningNumbers, bonusNumber);
    }

    @Test
    @DisplayName("당첨 통계를 정확하게 계산한다.")
    void calculateStatistics() {
        // given
        List<Lotto> userLottoList = List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12)), // 5등
                new Lotto(List.of(1, 2, 3, 4, 10, 11)), // 4등
                new Lotto(List.of(1, 2, 3, 4, 5, 10)), // 3등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),  // 2등
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),  // 1등
                new Lotto(List.of(10, 11, 12, 13, 14, 15)) // 낙첨
        );
        Lottos userLottos = new Lottos(userLottoList);

        // when
        Map<Rank, Integer> statistics = lottoService.calculateStatistics(userLottos, winningLotto);

        // then
        assertThat(statistics.get(Rank.FIFTH)).isEqualTo(1);
        assertThat(statistics.get(Rank.FOURTH)).isEqualTo(1);
        assertThat(statistics.get(Rank.THIRD)).isEqualTo(1);
        assertThat(statistics.get(Rank.SECOND)).isEqualTo(1);
        assertThat(statistics.get(Rank.FIRST)).isEqualTo(1);
        assertThat(statistics.get(Rank.MISS)).isNull(); // 낙첨은 통계에 포함되지 않음
    }

    @Test
    @DisplayName("총 수익률을 정확하게 계산한다.")
    void calculateProfitRate() {
        // given
        Map<Rank, Integer> statistics = Map.of(
                Rank.FIFTH, 1 // 5,000원
        );
        int purchaseAmount = 8000; // 8개 구매

        // when
        // 5000 / 8000 * 100 = 62.5
        double profitRate = lottoService.calculateProfitRate(statistics, purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(62.5);
    }
}