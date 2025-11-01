package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {

    @DisplayName("6개 일치하면 1등이다.")
    @Test
    void 여섯개_일치하면_1등이다() {
        Rank rank = Rank.valueOf(6, false);

        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @DisplayName("5개 일치하고 보너스가 일치하면 2등이다.")
    @Test
    void 다섯개_일치하고_보너스가_일치하면_2등이다() {
        Rank rank = Rank.valueOf(5, true);

        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @DisplayName("5개 일치하고 보너스가 불일치하면 3등이다.")
    @Test
    void 다섯개_일치하고_보너스가_불일치하면_3등이다() {
        Rank rank = Rank.valueOf(5, false);

        assertThat(rank).isEqualTo(Rank.THIRD);
    }

    @DisplayName("4개 일치하면 4등이다.")
    @Test
    void 네개_일치하면_4등이다() {
        Rank rank = Rank.valueOf(4, false);

        assertThat(rank).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("3개 일치하면 5등이다.")
    @Test
    void 세개_일치하면_5등이다() {
        Rank rank = Rank.valueOf(3, false);

        assertThat(rank).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("2개 이하 일치하면 꽝이다.")
    @Test
    void 두개_이하_일치하면_꽝이다() {
        Rank rank = Rank.valueOf(2, false);

        assertThat(rank).isEqualTo(Rank.NONE);
    }

    @DisplayName("1등의 상금은 2,000,000,000원이다.")
    @Test
    void 일등의_상금은_2_000_000_000원이다() {
        int prize = Rank.FIRST.getPrize();

        assertThat(prize).isEqualTo(2_000_000_000);
    }
}