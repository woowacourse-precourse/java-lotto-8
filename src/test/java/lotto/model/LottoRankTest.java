package lotto.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LottoRankTest {

    @Test
    void 여섯개가_일치하면_1등을_반환한다() {
        LottoRank rank = LottoRank.valueOf(6, false);
        assertThat(rank).isEqualTo(LottoRank.FIRST);
        assertThat(rank.getPrize()).isEqualTo(2000000000);
    }

    @Test
    void 다섯개가_일치하고_보너스_번호도_일치하면_2등을_반환한다() {
        LottoRank rank = LottoRank.valueOf(5, true);
        assertThat(rank).isEqualTo(LottoRank.SECOND);
        assertThat(rank.getPrize()).isEqualTo(30000000);
    }

    @Test
    void 네개가_일치하면_4등을_반환한다() {
        LottoRank rank = LottoRank.valueOf(4, false);
        assertThat(rank).isEqualTo(LottoRank.FOURTH);
        assertThat(rank.getPrize()).isEqualTo(50000);
    }

    @Test
    void 두개_이하로_일치하면_NONE을_반환한다() {
        assertThat(LottoRank.valueOf(2, false)).isEqualTo(LottoRank.NONE);
        assertThat(LottoRank.valueOf(1, false)).isEqualTo(LottoRank.NONE);
        assertThat(LottoRank.valueOf(0, false)).isEqualTo(LottoRank.NONE);
    }
}