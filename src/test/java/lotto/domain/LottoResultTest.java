package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lotto.Lotto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoResultTest {

    private WinningLotto winningLotto;
    private List<Lotto> userLottos;

    @BeforeEach
    void setUp() {
        winningLotto = new WinningLotto(
                new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 5, 6))),
                7
        );

        userLottos = List.of(
                new Lotto(new ArrayList<>(List.of(1, 2, 3, 10, 11, 12))),
                new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 10, 11))),
                new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 5, 10))),
                new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 5, 7))),
                new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 5, 6))),
                new Lotto(new ArrayList<>(List.of(10, 11, 12, 13, 14, 15)))
        );
    }

    @DisplayName("당첨 통계를 올바르게 생성한다.")
    @Test
    void getStatistics() {
        LottoResult result = new LottoResult(userLottos, winningLotto);
        Map<Rank, Integer> statistics = result.getStatistics();

        assertThat(statistics.get(Rank.FIRST)).isEqualTo(1);
        assertThat(statistics.get(Rank.SECOND)).isEqualTo(1);
        assertThat(statistics.get(Rank.THIRD)).isEqualTo(1);
        assertThat(statistics.get(Rank.FOURTH)).isEqualTo(1);
        assertThat(statistics.get(Rank.FIFTH)).isEqualTo(1);
        assertThat(statistics.get(Rank.MISS)).isEqualTo(1);
    }

    @DisplayName("총 수익률을 올바르게 계산한다.")
    @Test
    void calculateReturnRate() {
        int purchaseAmount = 6000;
        double expectedTotalPrize = 2_031_555_000.0;
        double expectedRate = (expectedTotalPrize / purchaseAmount) * 100.0;

        LottoResult result = new LottoResult(userLottos, winningLotto);
        double actualRate = result.calculateReturnRate(purchaseAmount);

        assertThat(actualRate).isEqualTo(expectedRate);
    }

    @DisplayName("1장 구매, 5등 당첨 시 수익률(62.5%)을 올바르게 계산한다.")
    @Test
    void calculateReturnRateSimple() {
        int purchaseAmount = 8000;

        List<Lotto> simpleLottos = List.of(
                new Lotto(new ArrayList<>(List.of(1, 2, 3, 10, 11, 12))),
                new Lotto(new ArrayList<>(List.of(10, 11, 12, 13, 14, 15))),
                new Lotto(new ArrayList<>(List.of(10, 11, 12, 13, 14, 16))),
                new Lotto(new ArrayList<>(List.of(10, 11, 12, 13, 14, 17))),
                new Lotto(new ArrayList<>(List.of(10, 11, 12, 13, 14, 18))),
                new Lotto(new ArrayList<>(List.of(10, 11, 12, 13, 14, 19))),
                new Lotto(new ArrayList<>(List.of(10, 11, 12, 13, 14, 20))),
                new Lotto(new ArrayList<>(List.of(10, 11, 12, 13, 14, 21)))
        );

        LottoResult result = new LottoResult(simpleLottos, winningLotto);
        double actualRate = result.calculateReturnRate(purchaseAmount);

        assertThat(actualRate).isEqualTo(62.5);
    }
}