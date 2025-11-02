package lotto.service;

import static org.assertj.core.api.Assertions.assertThat;

import lotto.domain.entity.Rank;
import lotto.domain.entity.Statistics;
import lotto.domain.vo.PurchasePrice;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ProfitServiceTest {

    @Test
    @DisplayName("총 상금과 구입 금액으로 수익률을 계산한다.")
    void 수익률_계산() {
        // given
        Statistics statistics = new Statistics();
        statistics.add(Rank.FIFTH);

        ProfitService profitService = new ProfitService();

        // when
        double rate = profitService.profitRatio(statistics, new PurchasePrice(8_000));

        // then
        assertThat(rate).isEqualTo(62.5);
    }
}