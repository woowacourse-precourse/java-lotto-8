package lotto.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class StatisticsTest {

    private WinningLotto winningLotto;
    private List<Lotto> userLottos;

    @BeforeEach
    void setUp() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;
        winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        userLottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),
                new Lotto(List.of(1, 2, 3, 4, 8, 9)),
                new Lotto(List.of(1, 2, 3, 8, 9, 10)),
                new Lotto(List.of(1, 2, 3, 8, 9, 11)),
                new Lotto(List.of(11, 12, 13, 14, 15, 16))
        );
    }

    @DisplayName("성공: 당첨 통계 집계 정확함.")
    @Test
    void calculateStatisticsTest() {
        Statistics statistics = new Statistics(userLottos, winningLotto);
        Map<Rank, Integer> results = statistics.getResults();

        assertThat(results.get(Rank.FIRST)).isEqualTo(1);
        assertThat(results.get(Rank.SECOND)).isEqualTo(1);
        assertThat(results.get(Rank.THIRD)).isEqualTo(1);
        assertThat(results.get(Rank.FOURTH)).isEqualTo(1);
        assertThat(results.get(Rank.FIFTH)).isEqualTo(2);
        assertThat(results.get(Rank.MISS)).isEqualTo(1);
    }

    @DisplayName("성공: 당첨 수익률이 정확함.")
    @Test
    void calculateROITest() {
        int purchaseAmount = userLottos.size() * 1000;
        Statistics statistics = new Statistics(userLottos, winningLotto);
        long totalPrize = Rank.FIRST.getPrizeMoney()
                + Rank.SECOND.getPrizeMoney()
                + Rank.THIRD.getPrizeMoney()
                + Rank.FOURTH.getPrizeMoney()
                + (Rank.FIFTH.getPrizeMoney() * 2);

        double expectedRoi  = ((double) totalPrize / purchaseAmount)* 100;

        assertThat(statistics.calculateROI(purchaseAmount)).isEqualTo(expectedRoi);
    }

    @DisplayName("성공: 예시 수익률이 정확히 계산됨")
    @Test
    void calculateExampleROITest() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto exampleWinningLotto = new WinningLotto(winningNumbers, 7);

        Lotto userLotto = new Lotto(List.of(1, 2, 3, 8, 9, 10));
        Statistics statistics = new Statistics(List.of(userLotto), exampleWinningLotto);
        int purchaseAmount = 8000;

        assertThat(statistics.calculateROI(purchaseAmount)).isEqualTo(62.5);
    }
}
