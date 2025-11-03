package lotto.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.offset;

@DisplayName("WinnerResult 통합 테스트")
public class WinnerResultTest {
    private WinningLotto winningLotto;

    @BeforeEach
    void setUp() {
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;
        this.winningLotto = new WinningLotto(winningNumbers, bonusNumber);
    }

    @Nested
    @DisplayName("of 메서드와 getCount 메서드는")
    class OfAndGetCount {

        @Test
        @DisplayName("실제 로또 리스트를 받아 각 등수별로 정확히 집계한다.")
        void of_WithRealLottos() {
            List<Lotto> userLottos = List.of(
                    new Lotto(List.of(1, 2, 3, 10, 11, 12)),
                    new Lotto(List.of(1, 2, 3, 4, 5, 8)),
                    new Lotto(List.of(1, 2, 3, 4, 5, 7)),
                    new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                    new Lotto(List.of(10, 11, 12, 13, 14, 15)),
                    new Lotto(List.of(10, 11, 12, 13, 14, 16))
            );
            WinnerResult result = WinnerResult.of(userLottos, winningLotto);

            assertThat(result.getCount(Rank.FIRST)).isEqualTo(1);
            assertThat(result.getCount(Rank.SECOND)).isEqualTo(1);
            assertThat(result.getCount(Rank.THIRD)).isEqualTo(1);
            assertThat(result.getCount(Rank.FOURTH)).isEqualTo(0);
            assertThat(result.getCount(Rank.FIFTH)).isEqualTo(1);
            assertThat(result.getCount(Rank.MISS)).isEqualTo(2);
        }
    }

    @Nested
    @DisplayName("calculateTotalPrizeMoney 메서드는")
    class CalculateTotalPrizeMoney {

        @Test
        @DisplayName("실제 로또 통계를 바탕으로 정확한 총 당첨금을 계산한다.")
        void calculateTotalPrize_WithRealLottos() {
            List<Lotto> userLottos = List.of(
                    new Lotto(List.of(1, 2, 3, 10, 11, 12)),
                    new Lotto(List.of(1, 2, 3, 4, 8, 9))
            );

            WinnerResult result = WinnerResult.of(userLottos, winningLotto);

            assertThat(result.calculateTotalPrizeMoney()).isEqualTo(55_000L);
        }
    }

    @Nested
    @DisplayName("calculateProfitRate 메서드는")
    class CalculateProfitRate {

        @Test
        @DisplayName("예제와 동일한 수익률(62.5%)을 정확히 계산한다.")
        void calculateProfitRate_Example() {
            List<Lotto> userLottos = List.of(
                    new Lotto(List.of(8, 21, 23, 41, 42, 43)),
                    new Lotto(List.of(3, 5, 11, 16, 32, 38)),
                    new Lotto(List.of(7, 11, 16, 35, 36, 44)),
                    new Lotto(List.of(1, 8, 11, 31, 41, 42)),
                    new Lotto(List.of(13, 14, 16, 38, 42, 45)),
                    new Lotto(List.of(7, 11, 30, 40, 42, 43)),
                    new Lotto(List.of(2, 13, 22, 32, 38, 45)),
                    new Lotto(List.of(1, 3, 5, 14, 22, 45))
            );
            int purchaseAmount = 8000;
            WinnerResult result = WinnerResult.of(userLottos, winningLotto);
            assertThat(result.calculateProfitRate(purchaseAmount)).isCloseTo(62.5, offset(0.001));
        }
    }
}
