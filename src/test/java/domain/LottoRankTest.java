package domain;

import org.junit.jupiter.api.Test;

import static domain.LottoRank.*;
import static org.assertj.core.api.Assertions.*;

class LottoRankTest {

    @Test
    void 로또_등수_검증_테스트() {
        // given
        LottoRank r1 = valueOf(6, false);
        LottoRank r2 = valueOf(5, true);
        LottoRank r3 = valueOf(5, false);
        LottoRank r4 = valueOf(4, false);
        LottoRank r5 = valueOf(3, true);
        LottoRank r6 = valueOf(1, false);

        // when  // then
        assertThat(r1).isEqualTo(SIX);
        assertThat(r2).isEqualTo(FIVE_AND_BONUS);
        assertThat(r3).isEqualTo(FIVE);
        assertThat(r4).isEqualTo(FOUR);
        assertThat(r5).isEqualTo(THREE);
        assertThat(r6).isEqualTo(MISS);
    }
}
