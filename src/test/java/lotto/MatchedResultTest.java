package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class MatchedResultTest {

    @Test
    void 랭크개수_반환() {
        MatchedResult matchedResult = new MatchedResult(List.of(Rank.SECOND, Rank.THIRD, Rank.FOURTH, Rank.THIRD));

        long count = matchedResult.countRank(Rank.THIRD);

        assertThat(count).isEqualTo(2L);
    }
}