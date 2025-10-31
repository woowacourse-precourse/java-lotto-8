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

    @Test
    void 등수별_당첨_금액을_계산() {
        MatchedResult matchedResult = new MatchedResult(List.of(Rank.SECOND, Rank.THIRD, Rank.FOURTH, Rank.THIRD));

        long prizeMoney = matchedResult.calcPrizeMoney(Rank.THIRD);

        assertThat(prizeMoney).isEqualTo(Rank.THIRD.getPrice() * 2);
    }

    @Test
    void 총_당첨_금액을_계산() {
        MatchedResult matchedResult = new MatchedResult(List.of(Rank.SECOND, Rank.THIRD, Rank.FOURTH, Rank.THIRD));

        long prizeMoney = matchedResult.totalPrizeMoney();

        assertThat(prizeMoney).isEqualTo(Rank.THIRD.getPrice() * 2 + Rank.SECOND.getPrice() + Rank.FOURTH.getPrice());
    }
}