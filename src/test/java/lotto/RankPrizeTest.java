package lotto;

import lotto.domain.Prize;
import lotto.domain.Rank;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class RankPrizeTest {
    @Test
    void prizeMapping() {
        assertThat(Rank.FIRST.prize()).isEqualTo(Prize.FIRST);
        assertThat(Rank.SECOND.prize()).isEqualTo(Prize.SECOND);
        assertThat(Rank.THIRD.prize()).isEqualTo(Prize.THIRD);
        assertThat(Rank.FOURTH.prize()).isEqualTo(Prize.FOURTH);
        assertThat(Rank.FIFTH.prize()).isEqualTo(Prize.FIFTH);
        assertThat(Rank.NONE.prize()).isEqualTo(Prize.NONE);
    }
}
