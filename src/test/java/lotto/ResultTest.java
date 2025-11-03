package lotto;

import lotto.domain.Rank;
import lotto.domain.Result;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ResultTest {

    @Test
    void 등수별_집계와_총상금_수익률() {
        Result r = new Result();
        r.add(Rank.FIFTH); // 5,000

        assertThat(r.countOf(Rank.FIFTH)).isEqualTo(1);
        assertThat(r.totalPrize()).isEqualTo(5_000);
        assertThat(r.yieldPercent(8_000)).isEqualTo("62.5%");
    }
}
