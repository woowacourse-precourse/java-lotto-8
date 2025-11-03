package lotto;

import lotto.enums.Rank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class RankTest {
    @DisplayName("매칭 6개 1등")
    @Test
    void match6_is_FIRST() {
        assertThat(Rank.from(6, false)).isEqualTo(Rank.FIRST);
        assertThat(Rank.from(6, true)).isEqualTo(Rank.FIRST);
    }

    @DisplayName("매칭 5개 + 보너스 2등, 보너스 아니면 3등")
    @Test
    void match5_with_or_without_bonus() {
        assertThat(Rank.from(5, true)).isEqualTo(Rank.SECOND);
        assertThat(Rank.from(5, false)).isEqualTo(Rank.THIRD);
    }

    @DisplayName("매칭 4개 4등, 3개 5등, 이외 탈락")
    @Test
    void others() {
        assertThat(Rank.from(4, false)).isEqualTo(Rank.FOURTH);
        assertThat(Rank.from(3, false)).isEqualTo(Rank.FIFTH);
        assertThat(Rank.from(2, false)).isEqualTo(Rank.NONE);
        assertThat(Rank.from(0, false)).isEqualTo(Rank.NONE);
    }
}
