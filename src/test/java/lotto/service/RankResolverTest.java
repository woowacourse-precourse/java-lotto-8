package lotto.service;

import static org.assertj.core.api.Assertions.assertThat;

import lotto.model.RankType;
import org.junit.jupiter.api.Test;

class RankResolverTest {

    @Test
    void 여섯개_일치면_FIRST() {
        assertThat(RankResolver.resolve(6, false)).isEqualTo(RankType.FIRST);
        assertThat(RankResolver.resolve(6, true)).isEqualTo(RankType.FIRST);
    }

    @Test
    void 다섯개_일치_보너스_일치면_SECOND() {
        assertThat(RankResolver.resolve(5, true)).isEqualTo(RankType.SECOND);
    }

    @Test
    void 다섯개_일치_보너스_불일치면_THIRD() {
        assertThat(RankResolver.resolve(5, false)).isEqualTo(RankType.THIRD);
    }

    @Test
    void 네개_일치면_FOURTH() {
        assertThat(RankResolver.resolve(4, false)).isEqualTo(RankType.FOURTH);
    }

    @Test
    void 세개_일치면_FIFTH() {
        assertThat(RankResolver.resolve(3, false)).isEqualTo(RankType.FIFTH);
    }

    @Test
    void 나머지는_NONE() {
        assertThat(RankResolver.resolve(2, false)).isEqualTo(RankType.NONE);
        assertThat(RankResolver.resolve(0, false)).isEqualTo(RankType.NONE);
    }
}