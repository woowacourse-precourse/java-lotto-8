package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class RankTest {
    @Test
    void 일치_개수_6개_보너스_불일치_1등() {
        Rank rank = Rank.of(6, false);

        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @Test
    void 일치_개수_5개_보너스_일치_2등() {
        Rank rank = Rank.of(5, true);

        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @Test
    void 일치_개수_5개_보너스_불일치_3등() {
        Rank rank = Rank.of(5, false);

        assertThat(rank).isEqualTo(Rank.THIRD);
    }

    @Test
    void 일치_개수_4개_4등() {
        Rank rank = Rank.of(4, false);

        assertThat(rank).isEqualTo(Rank.FOURTH);
    }

    @Test
    void 일치_개수_3개_5등() {
        Rank rank = Rank.of(3, false);

        assertThat(rank).isEqualTo(Rank.FIFTH);
    }

    @Test
    void 일치_개수_2개_이하_미당첨() {
        Rank rank = Rank.of(2, false);

        assertThat(rank).isEqualTo(Rank.NONE);
    }

    @Test
    void 일치_개수_0개_미당첨() {
        Rank rank = Rank.of(0, false);

        assertThat(rank).isEqualTo(Rank.NONE);
    }

    @Test
    void 등수별_상금_확인() {
        assertThat(Rank.FIRST.getPrize()).isEqualTo(2_000_000_000);
        assertThat(Rank.SECOND.getPrize()).isEqualTo(30_000_000);
        assertThat(Rank.THIRD.getPrize()).isEqualTo(1_500_000);
        assertThat(Rank.FOURTH.getPrize()).isEqualTo(50_000);
        assertThat(Rank.FIFTH.getPrize()).isEqualTo(5_000);
    }

    @Test
    void 미당첨_확인() {
        assertThat(Rank.NONE.isWinning()).isFalse();
    }

    @Test
    void 당첨_확인() {
        assertThat(Rank.FIRST.isWinning()).isTrue();
        assertThat(Rank.SECOND.isWinning()).isTrue();
        assertThat(Rank.THIRD.isWinning()).isTrue();
    }
}
