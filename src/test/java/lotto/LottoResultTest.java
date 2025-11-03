package lotto;

import lotto.domain.LottoResult;
import lotto.domain.Rank;
import org.junit.jupiter.api.Test;
import java.util.EnumMap;
import java.util.Map;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoResultTest {

    private Map<Rank, Integer> createEmptyStats() {
        Map<Rank, Integer> statistics = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.getRanksForStatistics()) {
            statistics.put(rank, 0);
        }
        return statistics;
    }

    @Test
    void 구매금액이_0일_때_수익률_0을_반환() {
        // given
        Map<Rank, Integer> stats = createEmptyStats();
        LottoResult result = new LottoResult(stats);
        int purchaseAmount = 0;

        // when
        double profitRate = result.calculateProfitRate(purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(0.0);
    }

    @Test
    void 당첨금이_0일_때_수익률은_0을_반환() {
        // given
        Map<Rank, Integer> stats = createEmptyStats();
        LottoResult result = new LottoResult(stats);
        int purchaseAmount = 8000;

        // when
        double profitRate = result.calculateProfitRate(purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(0.0);
    }

    @Test
    void 수익률을_정확히_계산_8000원_구매_5000원_당첨() {
        // given
        Map<Rank, Integer> stats = createEmptyStats();
        stats.put(Rank.FIFTH, 1);
        LottoResult result = new LottoResult(stats);
        int purchaseAmount = 8000;

        // when
        double profitRate = result.calculateProfitRate(purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(62.5);
    }

    @Test
    void 총_당첨금을_정확히_계산() {
        // given
        Map<Rank, Integer> stats = createEmptyStats();
        stats.put(Rank.FIFTH, 2);
        stats.put(Rank.FOURTH, 1);
        LottoResult result = new LottoResult(stats);
        int purchaseAmount = 100000;

        // when
        double profitRate = result.calculateProfitRate(purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(60.0);
    }

    @Test
    void getStatistics가_수정불가능한_맵을_반환() {
        // given
        Map<Rank, Integer> stats = createEmptyStats();
        stats.put(Rank.FIFTH, 1);
        LottoResult result = new LottoResult(stats);

        // when
        Map<Rank, Integer> unmodifiableStats = result.getStatistics();

        // then
        assertThatThrownBy(() -> unmodifiableStats.put(Rank.FOURTH, 10))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
