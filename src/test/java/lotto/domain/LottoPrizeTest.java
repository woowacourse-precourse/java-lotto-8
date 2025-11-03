package lotto.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class LottoPrizeTest {

    @Test
    void 등수_판정_테스트() {
        assertThat(LottoPrize.of(6, false)).isEqualTo(LottoPrize.FIRST);
        assertThat(LottoPrize.of(5, true)).isEqualTo(LottoPrize.SECOND);
        assertThat(LottoPrize.of(5, false)).isEqualTo(LottoPrize.THIRD);
        assertThat(LottoPrize.of(4, false)).isEqualTo(LottoPrize.FOURTH);
        assertThat(LottoPrize.of(3, false)).isEqualTo(LottoPrize.FIFTH);
        assertThat(LottoPrize.of(2, false)).isEqualTo(LottoPrize.NONE);
    }

    @Test
    void 등수는_상금을_알_수_있다() {
        assertThat(LottoPrize.FIRST.amount()).isEqualTo(2_000_000_000);
        assertThat(LottoPrize.FIFTH.amount()).isEqualTo(5_000);
    }
}
