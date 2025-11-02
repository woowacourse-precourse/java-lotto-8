package lotto.domain;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PurchasedLottosTest {

    @Test
    @DisplayName("로또들의 올바른 생성")
    void shouldGenerateValidLottos() {

        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    PurchaseAmount purchaseAmount = new PurchaseAmount("3000");
                    PurchasedLottos purchasedLottos = new PurchasedLottos(purchaseAmount);
                    Assertions.assertThat(purchasedLottos.getPurchasedLottos().get(0).getNumbers())
                            .isEqualTo(List.of(8, 21, 41, 42, 43, 44));
                    Assertions.assertThat(purchasedLottos.getPurchasedLottos().get(1).getNumbers())
                            .isEqualTo(List.of(5, 9, 12, 13, 29, 42));
                    Assertions.assertThat(purchasedLottos.getPurchasedLottos().get(2).getNumbers())
                            .isEqualTo(List.of(3, 6, 9, 12, 15, 18));

                },
                List.of(21, 8, 44, 41, 42, 43),
                List.of(5, 9, 12, 42, 13, 29),
                List.of(3, 6, 9, 12, 15, 18)
        );
    }

    @Test
    @DisplayName("구매한 로또들의 당첨 통계를 정확히 계산한다")
    void shouldCalculateStatisticsCorrectly() {

        Lotto winningNumbers = new Lotto(new ArrayList<>(List.of(1, 2, 3, 4, 5, 6)));
        WinningLotto winningLotto = new WinningLotto(winningNumbers, "7");
        PurchaseAmount purchaseAmount = new PurchaseAmount("5000");

        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    PurchasedLottos purchasedLottos = new PurchasedLottos(purchaseAmount);
                    LottoResult result = purchasedLottos.calculateStatistics(winningLotto);

                    Map<LottoRank, Integer> rankCounts = result.getRankCounts();

                    Assertions.assertThat(rankCounts.get(LottoRank.FIRST)).isEqualTo(1);
                    Assertions.assertThat((rankCounts.get(LottoRank.SECOND))).isEqualTo(1);
                    Assertions.assertThat((rankCounts.get(LottoRank.THIRD))).isEqualTo(1);
                    Assertions.assertThat((rankCounts.get(LottoRank.FOURTH))).isEqualTo(1);
                    Assertions.assertThat((rankCounts.get(LottoRank.FIFTH))).isEqualTo(1);
                    Assertions.assertThat((rankCounts.get(LottoRank.MISS))).isEqualTo(0);
                },
                List.of(1, 2, 3, 4, 5, 6),  // 1등
                List.of(1, 2, 3, 4, 5, 7),  // 2등
                List.of(1, 2, 3, 4, 5, 8),  // 3등
                List.of(1, 2, 3, 4, 8, 9),  // 4등
                List.of(1, 2, 3, 8, 9, 10)  // 5등
        );
    }

}
