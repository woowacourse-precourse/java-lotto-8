package lotto.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LottoRankTest {

    @Test
    void 여섯개_일치_시_1등을_반환한다() {
        LottoRank rank = LottoRank.valueOf(6, false);
        assertThat(rank).isEqualTo(LottoRank.FIRST);
        assertThat(rank.getPrize()).isEqualTo(2000000000);
    }

    @Test
    void 다섯개_일치_보너스_번호도_일치_시_2등을_반환한다() {
        LottoRank rank = LottoRank.valueOf(5, true);
        assertThat(rank).isEqualTo(LottoRank.SECOND);
        assertThat(rank.getPrize()).isEqualTo(30000000);
    }

    @Test
    void 네개_일치_시_4등을_반환한다() {
        LottoRank rank = LottoRank.valueOf(4, false);
        assertThat(rank).isEqualTo(LottoRank.FOURTH);
        assertThat(rank.getPrize()).isEqualTo(50000);
    }

    @Test
    void 두개_이하_일치_시_NONE을_반환한다() {
        assertThat(LottoRank.valueOf(2, false)).isEqualTo(LottoRank.NONE);
        assertThat(LottoRank.valueOf(1, false)).isEqualTo(LottoRank.NONE);
        assertThat(LottoRank.valueOf(0, false)).isEqualTo(LottoRank.NONE);
    }
}