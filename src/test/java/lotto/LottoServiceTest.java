package lotto;

import lotto.domain.Lotto;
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
        // 당첨 번호: 1, 2, 3, 4, 5, 6
        // 보너스 번호: 7
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        winningLotto = new WinningLotto(winningNumbers, 7);
    }

    @DisplayName("당첨 통계 계산 테스트")
    @Test
    void calculateStatistics() {
        // given
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 10, 11, 12)); // 5등 (3개)
        Lotto lotto2 = new Lotto(List.of(1, 2, 3, 4, 10, 11)); // 4등 (4개)
        Lotto lotto3 = new Lotto(List.of(1, 2, 3, 4, 5, 10)); // 3등 (5개)
        Lotto lotto4 = new Lotto(List.of(1, 2, 3, 4, 5, 7));  // 2등 (5개 + 보너스)
        Lotto lotto5 = new Lotto(List.of(1, 2, 3, 4, 5, 6));  // 1등 (6개)
        Lotto lotto6 = new Lotto(List.of(10, 11, 12, 13, 14, 15)); // 꽝 (MISS)
        List<Lotto> lottos = List.of(lotto1, lotto2, lotto3, lotto4, lotto5, lotto6);

        // when
        Map<Rank, Integer> statistics = lottoService.calculateStatistics(lottos, winningLotto);

        // then
        assertThat(statistics.get(Rank.FIRST)).isEqualTo(1);
        assertThat(statistics.get(Rank.SECOND)).isEqualTo(1);
        assertThat(statistics.get(Rank.THIRD)).isEqualTo(1);
        assertThat(statistics.get(Rank.FOURTH)).isEqualTo(1);
        assertThat(statistics.get(Rank.FIFTH)).isEqualTo(1);
        assertThat(statistics.get(Rank.MISS)).isEqualTo(1);
    }

    @DisplayName("수익률 계산 테스트 (8000원 구매 -> 5000원 당첨)")
    @Test
    void calculateProfitRateTest() {
        // given
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 10, 11, 12)); // 5등 (5,000원)
        Lotto lotto2 = new Lotto(List.of(10, 11, 12, 13, 14, 15)); // 꽝
        List<Lotto> lottos = List.of(lotto1, lotto2); // 2개 (2000원 구매 가정)

        int purchaseAmount = 8000; // 실행 예시와 동일하게 8000원 구매 가정
        Map<Rank, Integer> statistics = Map.of(Rank.FIFTH, 1); // 5등 1개 당첨

        // when
        // 5000 / 8000 * 100 = 62.5
        double profitRate = lottoService.calculateProfitRate(statistics, purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(62.5);
    }

    @DisplayName("수익률 계산 시 0으로 나누는 경우 0.0 반환")
    @Test
    void calculateProfitRateByZero() {
        // given
        int purchaseAmount = 0;
        Map<Rank, Integer> statistics = Map.of(Rank.FIFTH, 1);

        // when
        double profitRate = lottoService.calculateProfitRate(statistics, purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(0.0);
    }
}