package lotto.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {
    @Test
    void 일치_개수가_6개면_1등을_반환한다() {
        assertThat(Rank.of(6, false)).isEqualTo(Rank.FIRST);
    }

    @Test
    void 일치_개수가_5개이고_보너스_번호도_일치하면_2등을_반환한다() {
        assertThat(Rank.of(5, true)).isEqualTo(Rank.SECOND);
    }

    @Test
    void 일치_개수가_5개이고_보너스_번호가_불일치하면_3등을_반환한다() {
        assertThat(Rank.of(5, false)).isEqualTo(Rank.THIRD);
    }

    @Test
    void 일치_개수가_4개이고_보너스_번호가_불일치하면_4등을_반환한다() {
        assertThat(Rank.of(4, false)).isEqualTo(Rank.FOURTH);
    }

    @Test
    void 일치_개수가_4개이고_보너스_번호가_일치하여도_4등을_반환한다() {
        assertThat(Rank.of(4, true)).isEqualTo(Rank.FOURTH);
    }

    @Test
    void 일치_개수가_3개면_5등을_반환한다() {
        assertThat(Rank.of(3, false)).isEqualTo(Rank.FIFTH);
    }

    @Test
    void 일치_개수가_2개면_낙첨을_반환한다() {
        assertThat(Rank.of(2, false)).isEqualTo(Rank.NONE);
    }

    @Test
    void 일치_개수가_1개면_낙첨을_반환한다() {
        assertThat(Rank.of(1, true)).isEqualTo(Rank.NONE);
    }

    @Test
    void 등수에_따른_상금을_반환한다() {
        assertThat(Rank.FIRST.getPrize()).isEqualTo(2000000000);
    }
}