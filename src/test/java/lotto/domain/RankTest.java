package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Test;

@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
class RankTest {

    @Test
    void 여섯개_일치_시_보너스_여부와_관계없이_FIRST를_반환한다() {
        assertThat(Rank.from(6, true)).isEqualTo(Rank.FIRST);
        assertThat(Rank.from(6, false)).isEqualTo(Rank.FIRST);
    }

    @Test
    void 다섯개_일치_보너스_일치_시_SECOND를_반환한다() {
        assertThat(Rank.from(5, true)).isEqualTo(Rank.SECOND);
    }

    @Test
    void 다섯개_일치_보너스_불일치_시_THIRD를_반환한다() {
        assertThat(Rank.from(5, false)).isEqualTo(Rank.THIRD);
    }

    @Test
    void 네개_일치_시_보너스_여부와_관계없이_FOURTH를_반환한다() {
        assertThat(Rank.from(4, true)).isEqualTo(Rank.FOURTH);
        assertThat(Rank.from(4, false)).isEqualTo(Rank.FOURTH);
    }

    @Test
    void 세개_일치_시_FIFTH를_반환한다() {
        assertThat(Rank.from(3, true)).isEqualTo(Rank.FIFTH);
        assertThat(Rank.from(3, false)).isEqualTo(Rank.FIFTH);
    }

    @Test
    void 두개_이하_일치_시_MISS를_반환한다() {
        assertThat(Rank.from(2, true)).isEqualTo(Rank.MISS);
        assertThat(Rank.from(1, false)).isEqualTo(Rank.MISS);
        assertThat(Rank.from(0, false)).isEqualTo(Rank.MISS);
    }
}