package lotto.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoRankTest {

    @Test
    @DisplayName("정확한 등수 반환")
    void shouldReturnCorrectRank() {
        Assertions.assertThat(LottoRank.valueOf(4, false)).isEqualTo(LottoRank.FOURTH);
        Assertions.assertThat(LottoRank.valueOf(5, true)).isEqualTo(LottoRank.SECOND);
    }
}
