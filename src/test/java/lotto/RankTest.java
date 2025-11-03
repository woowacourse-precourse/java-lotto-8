package lotto;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class RankTest {

    @Test
    void FirstRank_Test() {
        assertThat(Rank.determineRank(6, true)).isEqualTo(Rank.FIRST);
        assertThat(Rank.determineRank(6, false)).isEqualTo(Rank.FIRST);
    }

    @Test
    void SecondRank_Test() {
        assertThat(Rank.determineRank(5, true)).isEqualTo(Rank.SECOND);
    }

    @Test
    void ThirdRank_Test() {
        assertThat(Rank.determineRank(5, false)).isEqualTo(Rank.THIRD);
    }

    @Test
    void FourthRank_Test() {
        assertThat(Rank.determineRank(4, true)).isEqualTo(Rank.FOURTH);
        assertThat(Rank.determineRank(4, false)).isEqualTo(Rank.FOURTH);
    }

    @Test
    void FifthRank_Test() {
        assertThat(Rank.determineRank(3, true)).isEqualTo(Rank.FIFTH);
        assertThat(Rank.determineRank(3, false)).isEqualTo(Rank.FIFTH);
    }

    @Test
    void MissRank_Test() {
        assertThat(Rank.determineRank(2, true)).isEqualTo(Rank.ZERO);
        assertThat(Rank.determineRank(2, false)).isEqualTo(Rank.ZERO);
        assertThat(Rank.determineRank(1, true)).isEqualTo(Rank.ZERO);
        assertThat(Rank.determineRank(0, false)).isEqualTo(Rank.ZERO);
    }
}