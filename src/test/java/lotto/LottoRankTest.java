package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LottoRankTest {
    @DisplayName("일치 개수와 보너스 여부에 따라 올바른 등수가 반환된다.")
    @Test
    void 등수_매칭_정상작동() {
        assertThat(LottoRank.from(6, false)).isEqualTo(LottoRank.FIRST);
        assertThat(LottoRank.from(5, true)).isEqualTo(LottoRank.SECOND);
        assertThat(LottoRank.from(5, false)).isEqualTo(LottoRank.THIRD);
        assertThat(LottoRank.from(4, false)).isEqualTo(LottoRank.FOURTH);
        assertThat(LottoRank.from(3, false)).isEqualTo(LottoRank.FIFTH);
    }
}
