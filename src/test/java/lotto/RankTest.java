package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {
    @DisplayName("6개 일치하면 1등이다")
    @Test
    void 여섯개_일치하면_1등() {
        Rank rank = Rank.valueOf(6, false);
        assertThat(rank).isEqualTo(Rank.FIRST);
        assertThat(rank.getPrize()).isEqualTo(2_000_000_000);
    }

    @DisplayName("5개 일치하고 보너스가 일치하면 2등이다")
    @Test
    void 다섯개_일치하고_보너스_일치하면_2등() {
        Rank rank = Rank.valueOf(5, true);
        assertThat(rank).isEqualTo(Rank.SECOND);
        assertThat(rank.getPrize()).isEqualTo(30_000_000);
    }

    @DisplayName("5개 일치하고 보너스가 불일치하면 3등이다")
    @Test
    void 다섯개_일치하고_보너스_불일치하면_3등() {
        Rank rank = Rank.valueOf(5, false);
        assertThat(rank).isEqualTo(Rank.THIRD);
        assertThat(rank.getPrize()).isEqualTo(1_500_000);
    }

    @DisplayName("4개 일치하면 4등이다")
    @Test
    void 네개_일치하면_4등() {
        Rank rank = Rank.valueOf(4, false);
        assertThat(rank).isEqualTo(Rank.FOURTH);
        assertThat(rank.getPrize()).isEqualTo(50_000);
    }

    @DisplayName("3개 일치하면 5등이다")
    @Test
    void 세개_일치하면_5등() {
        Rank rank = Rank.valueOf(3, false);
        assertThat(rank).isEqualTo(Rank.FIFTH);
        assertThat(rank.getPrize()).isEqualTo(5_000);
    }

    @DisplayName("2개 이하 일치하면 낙첨이다")
    @Test
    void 두개_이하_일치하면_낙첨() {
        assertThat(Rank.valueOf(2, false)).isEqualTo(Rank.NONE);
        assertThat(Rank.valueOf(1, false)).isEqualTo(Rank.NONE);
        assertThat(Rank.valueOf(0, false)).isEqualTo(Rank.NONE);
    }

    @DisplayName("낙첨은 당첨이 아니다")
    @Test
    void 낙첨은_당첨이_아니다() {
        assertThat(Rank.NONE.isWinning()).isFalse();
    }

    @DisplayName("5등부터 1등까지는 당첨이다")
    @Test
    void 등수는_당첨이다() {
        assertThat(Rank.FIFTH.isWinning()).isTrue();
        assertThat(Rank.FOURTH.isWinning()).isTrue();
        assertThat(Rank.THIRD.isWinning()).isTrue();
        assertThat(Rank.SECOND.isWinning()).isTrue();
        assertThat(Rank.FIRST.isWinning()).isTrue();
    }
}

