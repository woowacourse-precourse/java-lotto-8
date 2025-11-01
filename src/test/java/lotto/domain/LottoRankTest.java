package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import lotto.domain.rule.LottoRank;
import org.junit.jupiter.api.Test;

class LottoRankTest {

    @Test
    void 일치_6개면_1등() {
        assertThat(LottoRank.valueOf(6, false)).isEqualTo(LottoRank.FIRST);
    }

    @Test
    void 일치_5개_보너스일치면_2등() {
        assertThat(LottoRank.valueOf(5, true)).isEqualTo(LottoRank.SECOND);
    }

    @Test
    void 일치_5개_보너스불일치면_3등() {
        assertThat(LottoRank.valueOf(5, false)).isEqualTo(LottoRank.THIRD);
    }

    @Test
    void 일치_4개면_4등() {
        assertThat(LottoRank.valueOf(4, false)).isEqualTo(LottoRank.FOURTH);
    }

    @Test
    void 일치_3개면_5등() {
        assertThat(LottoRank.valueOf(3, false)).isEqualTo(LottoRank.FIFTH);
    }

    @Test
    void 그외면_miss() {
        assertThat(LottoRank.valueOf(2, false)).isEqualTo(LottoRank.MISS);
    }
}
