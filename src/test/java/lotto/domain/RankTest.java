package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {

    @DisplayName("6개 번호가 일치하면 1등이다.")
    @Test
    void valueOf_6_matches() {
        // given
        int matchCount = 6;
        boolean bonusMatch = false;

        // when
        Rank rank = Rank.valueOf(matchCount, bonusMatch);

        // then
        assertThat(rank).isEqualTo(Rank.FIRST);
    }
}
