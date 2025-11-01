package lotto;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class RankTest {
    @Test
    void 여섯개_맞으면_일등() {
        assertThat(Rank.findBy(6, false)).isEqualTo(Rank.FIRST);
    }

    @Test
    void 다섯개_맞고_보너스_맞으면_이등() {
        assertThat(Rank.findBy(5, true)).isEqualTo(Rank.SECOND);
    }

    @Test
    void 다섯개_맞고_보너스_틀리면_삼등() {
        assertThat(Rank.findBy(5, false)).isEqualTo(Rank.THIRD);
    }

    @Test
    void 네개_맞으면_사등() {
        assertThat(Rank.findBy(4, false)).isEqualTo(Rank.FOURTH);
    }

    @Test
    void 세개_맞으면_오등() {
        assertThat(Rank.findBy(3, false)).isEqualTo(Rank.FIFTH);
    }

    @Test
    void 두개_맞으면_낙첨() {
        assertThat(Rank.findBy(2, false)).isEqualTo(Rank.NONE);
    }

    @Test
    void 한개_맞으면_낙첨() {
        assertThat(Rank.findBy(1, false)).isEqualTo(Rank.NONE);
    }

    @Test
    void 다_틀리면_낙첨() {
        assertThat(Rank.findBy(0, false)).isEqualTo(Rank.NONE);
    }
}