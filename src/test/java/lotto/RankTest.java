package lotto;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class RankTest {
    @Test void match6_is_first() { assertThat(Rank.of(6, false)).isEqualTo(Rank.FIRST); }
    @Test void match5_bonus_is_second() { assertThat(Rank.of(5, true)).isEqualTo(Rank.SECOND); }
    @Test void match5_only_is_third() { assertThat(Rank.of(5, false)).isEqualTo(Rank.THIRD); }
    @Test void others_are_miss() { assertThat(Rank.of(2, false)).isEqualTo(Rank.MISS); }
}
