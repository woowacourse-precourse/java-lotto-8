package lotto.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class LottoResultTest {
    @Test
    void 집계와_수익률() {
        LottoResult r = new LottoResult();
        r.accumulate(Rank.FIFTH);
        r.accumulate(Rank.THIRD);
        assertThat(r.getCount(Rank.FIFTH)).isEqualTo(1);
        assertThat(r.totalPrize()).isEqualTo(Rank.FIFTH.getPrize() + Rank.THIRD.getPrize());
        assertThat(r.getYield(2000)).isGreaterThan(1.0);
    }
}
