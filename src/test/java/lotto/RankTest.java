package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {

    @DisplayName("6개 일치하면 1등이다.")
    @Test
    void 여섯개_일치하면_1등이다() {
        Rank rank = Rank.getRank(6, false);
        
        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @DisplayName("5개 일치하고 보너스 볼이 일치하면 2등이다.")
    @Test
    void 다섯개_일치하고_보너스_볼이_일치하면_2등이다() {
        Rank rank = Rank.getRank(5, true);
        
        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @DisplayName("5개 일치하면 3등이다.")
    @Test
    void 다섯개_일치하면_3등이다() {
        Rank rank = Rank.getRank(5, false);
        
        assertThat(rank).isEqualTo(Rank.THIRD);
    }

    @DisplayName("4개 일치하면 4등이다.")
    @Test
    void 네개_일치하면_4등이다() {
        Rank rank = Rank.getRank(4, false);
        
        assertThat(rank).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("3개 일치하면 5등이다.")
    @Test
    void 세개_일치하면_5등이다() {
        Rank rank = Rank.getRank(3, false);
        
        assertThat(rank).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("2개 이하 일치하면 낙첨이다.")
    @Test
    void 두개_이하_일치하면_낙첨이다() {
        Rank rank = Rank.getRank(2, false);
        
        assertThat(rank).isEqualTo(Rank.NONE);
    }

    @DisplayName("1등 당첨금은 2,000,000,000원이다.")
    @Test
    void 일등_당첨금은_20억원이다() {
        assertThat(Rank.FIRST.getPrizeMoney()).isEqualTo(2_000_000_000);
    }

    @DisplayName("2등 당첨금은 30,000,000원이다.")
    @Test
    void 이등_당첨금은_3천만원이다() {
        assertThat(Rank.SECOND.getPrizeMoney()).isEqualTo(30_000_000);
    }

    @DisplayName("3등 당첨금은 1,500,000원이다.")
    @Test
    void 삼등_당첨금은_150만원이다() {
        assertThat(Rank.THIRD.getPrizeMoney()).isEqualTo(1_500_000);
    }

    @DisplayName("4등 당첨금은 50,000원이다.")
    @Test
    void 사등_당첨금은_5만원이다() {
        assertThat(Rank.FOURTH.getPrizeMoney()).isEqualTo(50_000);
    }

    @DisplayName("5등 당첨금은 5,000원이다.")
    @Test
    void 오등_당첨금은_5천원이다() {
        assertThat(Rank.FIFTH.getPrizeMoney()).isEqualTo(5_000);
    }
}