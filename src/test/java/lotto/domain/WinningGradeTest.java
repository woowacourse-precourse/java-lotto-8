package lotto.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class WinningGradeTest {
    @Test
    void 일치_개수와_보너스_여부에_따라_등급을_찾는다() {
        assertThat(WinningGrade.findGrade(6, false)).isEqualTo(WinningGrade.FIRST);
        assertThat(WinningGrade.findGrade(5, true)).isEqualTo(WinningGrade.SECOND);
        assertThat(WinningGrade.findGrade(5, false)).isEqualTo(WinningGrade.THIRD);
        assertThat(WinningGrade.findGrade(4, false)).isEqualTo(WinningGrade.FOURTH);
        assertThat(WinningGrade.findGrade(3, false)).isEqualTo(WinningGrade.FIFTH);
    }

    @Test
    void 당첨되지_않은_경우_NONE을_반환한다() {
        assertThat(WinningGrade.findGrade(2, false)).isEqualTo(WinningGrade.NONE);
        assertThat(WinningGrade.findGrade(1, false)).isEqualTo(WinningGrade.NONE);
        assertThat(WinningGrade.findGrade(0, false)).isEqualTo(WinningGrade.NONE);
    }

    @Test
    void 각_등급의_상금을_올바르게_반환한다() {
        assertThat(WinningGrade.FIRST.getPrize()).isEqualTo(2_000_000_000);
        assertThat(WinningGrade.SECOND.getPrize()).isEqualTo(30_000_000);
        assertThat(WinningGrade.THIRD.getPrize()).isEqualTo(1_500_000);
        assertThat(WinningGrade.FOURTH.getPrize()).isEqualTo(50_000);
        assertThat(WinningGrade.FIFTH.getPrize()).isEqualTo(5_000);
    }

    @Test
    void 각_등급의_설명을_올바르게_반환한다() {
        assertThat(WinningGrade.FIRST.getDescription()).isEqualTo("6개 일치");
        assertThat(WinningGrade.SECOND.getDescription()).isEqualTo("5개 일치, 보너스 볼 일치");
        assertThat(WinningGrade.THIRD.getDescription()).isEqualTo("5개 일치");
        assertThat(WinningGrade.FOURTH.getDescription()).isEqualTo("4개 일치");
        assertThat(WinningGrade.FIFTH.getDescription()).isEqualTo("3개 일치");
    }
}
