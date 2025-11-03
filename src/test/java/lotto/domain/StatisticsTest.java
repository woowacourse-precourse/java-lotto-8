package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class StatisticsTest {

    @Test
    @DisplayName("당첨 통계를 정확히 계산한다")
    void calculateStatistics() {
        PurchaseAmount amount = new PurchaseAmount("3000");

        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6)); // 1등
        Lotto lotto2 = new Lotto(List.of(1, 2, 3, 4, 5, 7)); // 2등
        Lotto lotto3 = new Lotto(List.of(10, 11, 12, 13, 14, 15)); // 꽝
        Lottos userLottos = new Lottos(List.of(lotto1, lotto2, lotto3));

        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);

        Statistics statistics = new Statistics(userLottos, winningLotto);
        Map<Rank, Integer> result = statistics.getResult();

        assertThat(result.get(Rank.FIRST)).isEqualTo(1);
        assertThat(result.get(Rank.SECOND)).isEqualTo(1);
        assertThat(result.get(Rank.THIRD)).isEqualTo(0);
        assertThat(result.get(Rank.NONE)).isEqualTo(1);
    }

    @Test
    @DisplayName("수익률을 정확하게 계산한다 (소수점 포함)")
    void calculateProfitRate() {
        PurchaseAmount amount = new PurchaseAmount("8000");
        Lotto lotto = new Lotto(List.of(1, 2, 3, 10, 11, 12));
        Lottos userLottos = new Lottos(List.of(lotto));
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);

        Statistics statistics = new Statistics(userLottos, winningLotto);

        assertThat(statistics.calculateProfitRate(amount)).isEqualTo(62.5);
    }
}
