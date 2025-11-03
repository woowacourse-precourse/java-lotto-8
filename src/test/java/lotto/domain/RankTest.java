package lotto.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

public class RankTest {
    @Test
    void 로또_일치_개수에_따라_맞는_랭크를_반환한다() {
        Assertions.assertThat(Rank.findRank(5, true))
                .isNotEmpty().get()
                .isEqualTo(Rank.SECOND);
        Assertions.assertThat(Rank.findRank(6, false))
                .isNotEmpty().get()
                .isEqualTo(Rank.FIRST);
        Assertions.assertThat(Rank.findRank(2, false))
                .isEmpty();
    }
}
