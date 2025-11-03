package lotto;

import lotto.domain.Lotto;
import lotto.dto.LottoResultResponseDto;
import lotto.strategy.WinnerChecker;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class WinnerCheckerTest {
    private final WinnerChecker winnerChecker = new WinnerChecker();

    @Test
    @DisplayName("여러 케이스가 섞여있는 경우 통계를 보여준다")
    void 당첨_로또를_통계로_보여준다() {
        Lotto winLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonus = 7;
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12)),
                new Lotto(List.of(1, 2, 3, 4, 11, 12)),
                new Lotto(List.of(1, 2, 3, 4, 5, 12)),
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(10, 11, 12, 13, 14, 15))
        );

        LottoResultResponseDto result = winnerChecker.getResultStatus(lottos, winLotto, bonus);

        assertThat(result.match3Count()).isEqualTo(1);
        assertThat(result.match4Count()).isEqualTo(1);
        assertThat(result.match5Count()).isEqualTo(1);
        assertThat(result.matchBonusCount()).isEqualTo(1);
        assertThat(result.match6Count()).isEqualTo(1);

        double expectedTotalPrize = 5_000 + 50_000 + 1_500_000 + 30_000_000 + 2_000_000_000;
        double expectedPurchaseAmount = 6 * 1000.0;
        double expectedProfitRate = (expectedTotalPrize / expectedPurchaseAmount) * 100;
        assertThat(result.profitRate()).isEqualTo(expectedProfitRate);
    }
}
