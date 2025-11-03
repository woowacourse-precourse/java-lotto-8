package lotto;

import lotto.domain.Rank;
import lotto.domain.Result;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class ResultTest {

    @Test
    void 등수별_개수_증가() {
        Result result = new Result();
        result.increment(Rank.FIFTH);
        result.increment(Rank.FIFTH);
        result.increment(Rank.FIRST);

        assertThat(result.getRankCount(Rank.FIFTH)).isEqualTo(2);
        assertThat(result.getRankCount(Rank.FIRST)).isEqualTo(1);
    }

    @Test
    void 수익률_계산() {
        Result result = new Result();
        result.increment(Rank.FIFTH); // 5000원
        result.increment(Rank.FIRST); // 2_000_000_000원
        result.setPurchaseAmount(10_000); // 10,000원 구매

        double yield = result.calculateYield();
        assertThat(yield).isEqualTo((5000 + 2_000_000_000) / 10_000.0 * 100);
    }
}