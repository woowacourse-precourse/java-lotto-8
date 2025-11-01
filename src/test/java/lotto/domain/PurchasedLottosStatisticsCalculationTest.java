package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import lotto.domain.aggregate.PurchasedLottosStatistics;
import lotto.domain.rule.LottoRank;
import lotto.domain.vo.Money;
import org.junit.jupiter.api.Test;

class PurchasedLottosStatisticsCalculationTest {

    @Test
    void 총상금과_수익률_계산() {
        Map<LottoRank, Integer> counts = Map.of(
                LottoRank.FIRST, 0,
                LottoRank.SECOND, 0,
                LottoRank.THIRD, 0,
                LottoRank.FOURTH, 0,
                LottoRank.FIFTH, 1,
                LottoRank.MISS, 0
        );

        Money money = new Money(8000);
        PurchasedLottosStatistics stats = new PurchasedLottosStatistics(counts, money);

        assertThat(stats.totalPrize()).isEqualTo(5_000L);
        assertThat(stats.profitRate()).isEqualTo(62.5);
    }

    @Test
    void 당첨없으면_수익률은_0점() {
        Map<LottoRank, Integer> counts = Map.of(
                LottoRank.FIRST, 0,
                LottoRank.SECOND, 0,
                LottoRank.THIRD, 0,
                LottoRank.FOURTH, 0,
                LottoRank.FIFTH, 0,
                LottoRank.MISS, 3
        );

        Money money = new Money(1000);
        PurchasedLottosStatistics stats = new PurchasedLottosStatistics(counts, money);

        assertThat(stats.totalPrize()).isEqualTo(0L);
        assertThat(stats.profitRate()).isEqualTo(0.0);
    }
}
