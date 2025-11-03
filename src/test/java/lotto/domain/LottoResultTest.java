package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.EnumMap;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoResultTest {

    @DisplayName("수익률을 계산한다")
    @Test
    void 수익률_계산() {
        Map<Rank, Integer> rankCounts = new EnumMap<>(Rank.class);
        rankCounts.put(Rank.FIFTH, 1);

        LottoResult result = new LottoResult(rankCounts, 8000);
        Profit profit = result.calculateProfit();

        assertThat(profit.getRate()).isEqualTo(62.5);
    }

    @DisplayName("모두 낙첨이면 수익률은 0이다")
    @Test
    void 낙첨_수익률() {
        Map<Rank, Integer> rankCounts = new EnumMap<>(Rank.class);
        rankCounts.put(Rank.NONE, 8);

        LottoResult result = new LottoResult(rankCounts, 8000);
        Profit profit = result.calculateProfit();

        assertThat(profit.getRate()).isEqualTo(0.0);
    }
}