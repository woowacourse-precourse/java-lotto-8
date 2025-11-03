package lotto;

import lotto.domain.Rank;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

class RankTest {

    @Test
    void 매치개수_6개면_1등을_반환한다() {
        // given
        int matchCount = 6;
        boolean matchBonus = false;

        // when
        Rank rank = Rank.valueOf(matchCount, matchBonus);

        // then
        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @Test
    void 매치개수_6개이고_보너스가_맞아도_1등을_반환한다() {
        // given
        int matchCount = 6;
        boolean matchBonus = true;

        // when
        Rank rank = Rank.valueOf(matchCount, matchBonus);

        // then
        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @Test
    void 매치개수_5개이고_보너스가_맞으면_2등을_반환한다() {
        // given
        int matchCount = 5;
        boolean matchBonus = true;

        // when
        Rank rank = Rank.valueOf(matchCount, matchBonus);

        // then
        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @Test
    void 매치개수_5개이고_보너스가_틀리면_3등을_반환한다() {
        // given
        int matchCount = 5;
        boolean matchBonus = false;

        // when
        Rank rank = Rank.valueOf(matchCount, matchBonus);

        // then
        assertThat(rank).isEqualTo(Rank.THIRD);
    }

    @Test
    void 매치개수_4개면_4등을_반환한다() {
        // given
        int matchCount = 4;
        boolean matchBonus = false;

        // when
        Rank rank = Rank.valueOf(matchCount, matchBonus);

        // then
        assertThat(rank).isEqualTo(Rank.FOURTH);
    }

    @Test
    void 매치개수_3개면_5등을_반환한다() {
        // given
        int matchCount = 3;
        boolean matchBonus = true;

        // when
        Rank rank = Rank.valueOf(matchCount, matchBonus);

        // then
        assertThat(rank).isEqualTo(Rank.FIFTH);
    }

    @Test
    void 매치개수_2개_이하면_MISS를_반환한다() {
        // given
        int matchCount = 2;
        boolean matchBonus = true;

        // when
        Rank rank = Rank.valueOf(matchCount, matchBonus);

        // then
        assertThat(rank).isEqualTo(Rank.MISS);
    }

    @Test
    void getRanksForStatistics는_MISS를_제외한_5개의_등수를_반환한다() {
        // when
        List<Rank> ranks = Rank.getRanksForStatistics();

        // then
        assertThat(ranks).hasSize(5)
                .contains(Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST)
                .doesNotContain(Rank.MISS);
    }
}