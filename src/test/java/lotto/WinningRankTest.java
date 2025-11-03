package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class WinningRankTest {
    @Test
    void 일치_개수가_6개이면_1등이다() {
        WinningRank rank = WinningRank.determine(6, false);

        assertThat(rank).isEqualTo(WinningRank.FIRST);
        assertThat(rank.getPrize()).isEqualTo(2_000_000_000);
    }

    @Test
    void 일치_개수가_5개이고_보너스가_있으면_2등이다() {
        WinningRank rank = WinningRank.determine(5, true);

        assertThat(rank).isEqualTo(WinningRank.SECOND);
        assertThat(rank.getPrize()).isEqualTo(30_000_000);
    }

    @Test
    void 일치_개수가_5개이고_보너스가_없으면_3등이다() {
        WinningRank rank = WinningRank.determine(5, false);

        assertThat(rank).isEqualTo(WinningRank.THIRD);
        assertThat(rank.getPrize()).isEqualTo(1_500_000);
    }

    @Test
    void 일치_개수가_4개이면_4등이다() {
        WinningRank rank = WinningRank.determine(4, false);

        assertThat(rank).isEqualTo(WinningRank.FOURTH);
        assertThat(rank.getPrize()).isEqualTo(50_000);
    }

    @Test
    void 일치_개수가_3개이면_5등이다() {
        WinningRank rank = WinningRank.determine(3, false);

        assertThat(rank).isEqualTo(WinningRank.FIFTH);
        assertThat(rank.getPrize()).isEqualTo(5_000);
    }

    @Test
    void 일치_개수가_2개_이하면_당첨되지_않는다() {
        WinningRank rank = WinningRank.determine(2, false);

        assertThat(rank).isEqualTo(WinningRank.NONE);
        assertThat(rank.getPrize()).isEqualTo(0);
    }
}

