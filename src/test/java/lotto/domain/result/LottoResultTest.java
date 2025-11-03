package lotto.domain.result;

import lotto.config.constants.LottoConstants;
import lotto.domain.model.Lotto;
import lotto.domain.model.Lottos;
import lotto.domain.model.WinningLotto;
import lotto.domain.model.Rank;
import lotto.domain.result.LottoResult;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {

    private final List<Integer> WINNING_NUMBERS = List.of(1, 2, 3, 4, 5, 6);
    private final int BONUS_NUMBER = 7;

    @DisplayName("구매 로또와 당첨 로또를 비교하여 Rank별 당첨 횟수를 정확히 집계해야 한다.")
    @Test
    void shouldCalculateWinningCountsCorrectly() {
        WinningLotto winningLotto = new WinningLotto(WINNING_NUMBERS, BONUS_NUMBER);

        // 5등 1개, 2등 1개, 꽝 1개
        List<Lotto> purchasedLottos = List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12)),
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),
                new Lotto(List.of(10, 20, 30, 40, 41, 42))
        );
        Lottos lottos = new Lottos(purchasedLottos);

        LottoResult result = new LottoResult(lottos, winningLotto);
        Map<Rank, Long> actualCounts = result.getWinningCounts();

        assertThat(actualCounts).containsEntry(Rank.SECOND, 1L);
        assertThat(actualCounts).containsEntry(Rank.FIFTH, 1L);
        assertThat(actualCounts).containsEntry(Rank.FIRST, 0L);
        assertThat(actualCounts).containsEntry(Rank.THIRD, 0L);
        assertThat(actualCounts).containsEntry(Rank.FOURTH, 0L);
    }

    @DisplayName("총 상금과 구매 금액을 기준으로 수익률을 정확하게 계산해야 한다.")
    @Test
    void shouldCalculateProfitRateCorrectly() {
        WinningLotto winningLotto = new WinningLotto(WINNING_NUMBERS, BONUS_NUMBER);

        // 5등 1개, 2등 1개, 꽝 1개
        List<Lotto> purchasedLottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),
                new Lotto(List.of(1, 2, 3, 10, 11, 12)),
                new Lotto(List.of(20, 30, 40, 41, 42, 43))
        );
        Lottos lottos = new Lottos(purchasedLottos);

        long expectedPrize = Rank.THIRD.getPrize() + Rank.FIFTH.getPrize(); // 1,505,000
        int totalPurchasePrice = lottos.getCount() * LottoConstants.LOTTO_PRICE; // 3,000

        double rawRate = (double) expectedPrize / totalPurchasePrice * 100;
        double expectedProfitRate = Math.round(rawRate * 100) / 100.0; // 501.67

        LottoResult result = new LottoResult(lottos, winningLotto);
        assertThat(result.getProfitRate()).isEqualTo(expectedProfitRate);
    }
}
